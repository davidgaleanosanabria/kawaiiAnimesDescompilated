package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import coil3.disk.DiskCache;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: ResizableImageDiskCache.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0002*+B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0005J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010(\u001a\u00020\u001eH\u0016J\b\u0010)\u001a\u00020\u001eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018Ê\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0000¨\u0006,"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;", "Lcoil3/disk/DiskCache;", "directory", "Lokio/Path;", "initialMaxBytes", "", "<init>", "(Lokio/Path;J)V", "getDirectory", "()Lokio/Path;", "lock", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheLock;", "requestedMaxBytes", "delegate", "handles", "", "closed", "", "fileSystem", "Lokio/FileSystem;", "getFileSystem", "()Lokio/FileSystem;", "size", "getSize", "()J", "maxSize", "getMaxSize", "build", "bytes", "resize", "", "applyPendingLimit", "finished", "openSnapshot", "Lcoil3/disk/DiskCache$Snapshot;", "key", "", "openEditor", "Lcoil3/disk/DiskCache$Editor;", "remove", "clear", "shutdown", "Snapshot", "Editor", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nResizableImageDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResizableImageDiskCache.kt\ncom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public final class ResizableImageDiskCache implements DiskCache {
    private final Path directory;
    private final CacheLock lock;
    private long requestedMaxBytes;
    private DiskCache delegate;
    private int handles;
    private boolean closed;

    @JvmField
    private static int $stable;

    public ResizableImageDiskCache(Path directory, long initialMaxBytes) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
        this.lock = new CacheLock();
        this.requestedMaxBytes = initialMaxBytes;
        this.delegate = build(initialMaxBytes);
    }

    public final Path getDirectory() {
        return this.directory;
    }

    public final FileSystem getFileSystem() {
        return this.delegate.getFileSystem();
    }

    public final long getSize() {
        return ((Number) this.lock.withLock(() -> {
            return _get_size_$lambda$0(r1);
        })).longValue();
    }

    private static final long _get_size_$lambda$0(ResizableImageDiskCache this$0) {
        return this$0.delegate.getSize();
    }

    public final long getMaxSize() {
        return ((Number) this.lock.withLock(() -> {
            return _get_maxSize_$lambda$0(r1);
        })).longValue();
    }

    private static final long _get_maxSize_$lambda$0(ResizableImageDiskCache this$0) {
        return this$0.requestedMaxBytes;
    }

    private final DiskCache build(long bytes) {
        return new DiskCache.Builder().directory(getDirectory()).maxSizeBytes(bytes).build();
    }

    public final void resize(long bytes) {
        this.lock.withLock(() -> {
            return resize$lambda$0(r1, r2);
        });
    }

    private static final Unit resize$lambda$0(long $bytes, ResizableImageDiskCache this$0) {
        if (!($bytes > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this$0.requestedMaxBytes = $bytes;
        this$0.applyPendingLimit();
        return Unit.INSTANCE;
    }

    private final void applyPendingLimit() {
        if (this.closed || this.handles != 0 || this.delegate.getMaxSize() == this.requestedMaxBytes) {
            return;
        }
        if (this.requestedMaxBytes < this.delegate.getMaxSize()) {
            this.delegate.clear();
        }
        this.delegate.shutdown();
        this.delegate = build(this.requestedMaxBytes);
    }

    private final void finished() {
        this.handles--;
        if (!(this.handles >= 0)) {
            throw new IllegalStateException("Check failed.");
        }
        applyPendingLimit();
    }

    public final DiskCache.Snapshot openSnapshot(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (DiskCache.Snapshot) this.lock.withLock(() -> {
            return openSnapshot$lambda$0(r1, r2);
        });
    }

    private static final Snapshot openSnapshot$lambda$0(ResizableImageDiskCache this$0, String $key) {
        DiskCache.Snapshot it;
        if (this$0.closed) {
            return null;
        }
        this$0.applyPendingLimit();
        if (this$0.delegate.getMaxSize() != this$0.requestedMaxBytes || (it = this$0.delegate.openSnapshot($key)) == null) {
            return null;
        }
        this$0.handles++;
        return new Snapshot(this$0, it);
    }

    public final DiskCache.Editor openEditor(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (DiskCache.Editor) this.lock.withLock(() -> {
            return openEditor$lambda$0(r1, r2);
        });
    }

    private static final Editor openEditor$lambda$0(ResizableImageDiskCache this$0, String $key) {
        DiskCache.Editor it;
        if (this$0.closed) {
            return null;
        }
        this$0.applyPendingLimit();
        if (this$0.delegate.getMaxSize() != this$0.requestedMaxBytes || (it = this$0.delegate.openEditor($key)) == null) {
            return null;
        }
        this$0.handles++;
        return new Editor(this$0, it);
    }

    public final boolean remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Boolean) this.lock.withLock(() -> {
            return remove$lambda$0(r1, r2);
        })).booleanValue();
    }

    private static final boolean remove$lambda$0(ResizableImageDiskCache this$0, String $key) {
        return !this$0.closed && this$0.delegate.remove($key);
    }

    public final void clear() {
        this.lock.withLock(() -> {
            return clear$lambda$0(r1);
        });
    }

    private static final Unit clear$lambda$0(ResizableImageDiskCache this$0) {
        if (!this$0.closed) {
            this$0.delegate.clear();
        }
        return Unit.INSTANCE;
    }

    public final void shutdown() {
        this.lock.withLock(() -> {
            return shutdown$lambda$0(r1);
        });
    }

    private static final Unit shutdown$lambda$0(ResizableImageDiskCache this$0) {
        this$0.closed = true;
        this$0.delegate.shutdown();
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ResizableImageDiskCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache$Snapshot.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache$Snapshot;", "Lcoil3/disk/DiskCache$Snapshot;", "snapshot", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;Lcoil3/disk/DiskCache$Snapshot;)V", "done", "", "metadata", "Lokio/Path;", "getMetadata", "()Lokio/Path;", "data", "getData", "close", "", "closeAndOpenEditor", "Lcoil3/disk/DiskCache$Editor;", "KawaiiAnimesKMP:composeApp"})
    private final class Snapshot implements DiskCache.Snapshot {
        private final DiskCache.Snapshot snapshot;
        private boolean done;
        private /* synthetic */ ResizableImageDiskCache this$0;

        public Snapshot(ResizableImageDiskCache this$0, DiskCache.Snapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.this$0 = this$0;
            this.snapshot = snapshot;
        }

        public final Path getMetadata() {
            return this.snapshot.getMetadata();
        }

        public final Path getData() {
            return this.snapshot.getData();
        }

        public final void close() {
            CacheLock cacheLock = this.this$0.lock;
            ResizableImageDiskCache resizableImageDiskCache = this.this$0;
            cacheLock.withLock(() -> {
                return close$lambda$0(r1, r2);
            });
        }

        private static final Unit close$lambda$0(Snapshot this$0, ResizableImageDiskCache this$1) {
            if (!this$0.done) {
                this$0.done = true;
                try {
                    this$0.snapshot.close();
                } finally {
                    ResizableImageDiskCache.access$finished(this$1);
                }
            }
            return Unit.INSTANCE;
        }

        public final DiskCache.Editor closeAndOpenEditor() {
            CacheLock cacheLock = this.this$0.lock;
            ResizableImageDiskCache resizableImageDiskCache = this.this$0;
            return (DiskCache.Editor) cacheLock.withLock(() -> {
                return closeAndOpenEditor$lambda$0(r1, r2);
            });
        }

        private static final Editor closeAndOpenEditor$lambda$0(Snapshot this$0, ResizableImageDiskCache this$1) throws Exception {
            if (!(!this$0.done)) {
                throw new IllegalStateException("Check failed.");
            }
            this$0.done = true;
            try {
                DiskCache.Editor next = this$0.snapshot.closeAndOpenEditor();
                if (next != null) {
                    return new Editor(this$1, next);
                }
                ResizableImageDiskCache.access$finished(this$1);
                return null;
            } catch (Exception e) {
                ResizableImageDiskCache.access$finished(this$1);
                throw e;
            }
        }
    }

    /* JADX INFO: compiled from: ResizableImageDiskCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache$Editor.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache$Editor;", "Lcoil3/disk/DiskCache$Editor;", "editor", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;Lcoil3/disk/DiskCache$Editor;)V", "done", "", "metadata", "Lokio/Path;", "getMetadata", "()Lokio/Path;", "data", "getData", "commit", "", "abort", "commitAndOpenSnapshot", "Lcoil3/disk/DiskCache$Snapshot;", "KawaiiAnimesKMP:composeApp"})
    private final class Editor implements DiskCache.Editor {
        private final DiskCache.Editor editor;
        private boolean done;
        private /* synthetic */ ResizableImageDiskCache this$0;

        public Editor(ResizableImageDiskCache this$0, DiskCache.Editor editor) {
            Intrinsics.checkNotNullParameter(editor, "editor");
            this.this$0 = this$0;
            this.editor = editor;
        }

        public final Path getMetadata() {
            return this.editor.getMetadata();
        }

        public final Path getData() {
            return this.editor.getData();
        }

        public final void commit() {
            CacheLock cacheLock = this.this$0.lock;
            ResizableImageDiskCache resizableImageDiskCache = this.this$0;
            cacheLock.withLock(() -> {
                return commit$lambda$0(r1, r2);
            });
        }

        private static final Unit commit$lambda$0(Editor this$0, ResizableImageDiskCache this$1) {
            if (!(!this$0.done)) {
                throw new IllegalStateException("Check failed.");
            }
            this$0.done = true;
            try {
                this$0.editor.commit();
                return Unit.INSTANCE;
            } finally {
                ResizableImageDiskCache.access$finished(this$1);
            }
        }

        public final void abort() {
            CacheLock cacheLock = this.this$0.lock;
            ResizableImageDiskCache resizableImageDiskCache = this.this$0;
            cacheLock.withLock(() -> {
                return abort$lambda$0(r1, r2);
            });
        }

        private static final Unit abort$lambda$0(Editor this$0, ResizableImageDiskCache this$1) {
            if (!this$0.done) {
                this$0.done = true;
                try {
                    this$0.editor.abort();
                } finally {
                    ResizableImageDiskCache.access$finished(this$1);
                }
            }
            return Unit.INSTANCE;
        }

        public final DiskCache.Snapshot commitAndOpenSnapshot() {
            CacheLock cacheLock = this.this$0.lock;
            ResizableImageDiskCache resizableImageDiskCache = this.this$0;
            return (DiskCache.Snapshot) cacheLock.withLock(() -> {
                return commitAndOpenSnapshot$lambda$0(r1, r2);
            });
        }

        private static final Snapshot commitAndOpenSnapshot$lambda$0(Editor this$0, ResizableImageDiskCache this$1) throws Exception {
            if (!(!this$0.done)) {
                throw new IllegalStateException("Check failed.");
            }
            this$0.done = true;
            try {
                DiskCache.Snapshot next = this$0.editor.commitAndOpenSnapshot();
                if (next != null) {
                    return new Snapshot(this$1, next);
                }
                ResizableImageDiskCache.access$finished(this$1);
                return null;
            } catch (Exception e) {
                ResizableImageDiskCache.access$finished(this$1);
                throw e;
            }
        }
    }

    public static final /* synthetic */ void access$finished(ResizableImageDiskCache $this) {
        $this.handles--;
        if (!($this.handles >= 0)) {
            throw new IllegalStateException("Check failed.");
        }
        $this.applyPendingLimit();
    }
}
