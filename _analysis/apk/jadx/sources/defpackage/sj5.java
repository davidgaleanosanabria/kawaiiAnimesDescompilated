package defpackage;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sj5 implements Closeable {
    public boolean D;
    public int E;
    public final ReentrantLock F = new ReentrantLock();
    public final RandomAccessFile G;

    public sj5(RandomAccessFile randomAccessFile) {
        this.G = randomAccessFile;
    }

    public final kz3 b(long j) {
        ReentrantLock reentrantLock = this.F;
        reentrantLock.lock();
        try {
            if (this.D) {
                throw new IllegalStateException("closed");
            }
            this.E++;
            reentrantLock.unlock();
            return new kz3(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.F;
        reentrantLock.lock();
        try {
            if (!this.D) {
                this.D = true;
                if (this.E == 0) {
                    reentrantLock.unlock();
                    synchronized (this) {
                        this.G.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.F;
        reentrantLock.lock();
        try {
            if (this.D) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.G.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
