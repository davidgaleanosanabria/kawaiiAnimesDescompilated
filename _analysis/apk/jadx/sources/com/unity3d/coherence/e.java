package com.unity3d.coherence;

import defpackage.a02;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements AutoCloseable {
    public final long D;
    public final ReentrantReadWriteLock E = new ReentrantReadWriteLock();
    public final AtomicInteger F = new AtomicInteger();
    public byte[] G;
    public long[] H;
    public boolean I;

    public e(long j, byte[] bArr) throws a02 {
        if (bArr.length == 0) {
            throw new a02("wasmBytes is null or empty");
        }
        this.D = j;
        this.G = (byte[]) bArr.clone();
        this.H = new long[1];
        try {
            b();
        } catch (a02 e) {
            long[] jArr = this.H;
            if (jArr != null) {
                for (int i = 0; i < jArr.length; i++) {
                    long j2 = jArr[i];
                    if (j2 != 0) {
                        CoherenceBridge.vmDrop(this.D, j2);
                        jArr[i] = 0;
                    }
                }
            }
            throw e;
        }
    }

    public final void b() throws a02 {
        for (int i = 0; i < this.H.length; i++) {
            byte[] bArr = this.G;
            long j = this.D;
            long jVmCreate = CoherenceBridge.vmCreate(j, bArr);
            if (jVmCreate == 0) {
                throw new a02("create_vm failed on slot " + i + ": " + CoherenceBridge.vmLastError(j));
            }
            this.H[i] = jVmCreate;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.E;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!this.I) {
                this.I = true;
                long[] jArr = this.H;
                if (jArr != null) {
                    for (int i = 0; i < jArr.length; i++) {
                        long j = jArr[i];
                        if (j != 0) {
                            CoherenceBridge.vmDrop(this.D, j);
                            jArr[i] = 0;
                        }
                    }
                }
                this.H = new long[0];
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public final byte[] d(byte[] bArr) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.E;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (this.I) {
                throw new a02("pipeline closed");
            }
            if (this.H.length == 0) {
                throw new a02("no VMs");
            }
            int iFloorMod = Math.floorMod(this.F.getAndIncrement(), this.H.length);
            long j = this.H[iFloorMod];
            if (j == 0) {
                throw new a02("slot " + iFloorMod + " has no VM");
            }
            try {
                VmInvokeResult vmInvokeResultVmInvokeMain = CoherenceBridge.vmInvokeMain(this.D, j, bArr);
                if (vmInvokeResultVmInvokeMain.status != 0) {
                    String str = vmInvokeResultVmInvokeMain.errorMessage;
                    if (str == null) {
                        str = "";
                    }
                    throw new a02(str);
                }
                byte[] bArr2 = vmInvokeResultVmInvokeMain.bytes;
                if (bArr2 == null) {
                    bArr2 = new byte[0];
                }
                reentrantReadWriteLock.readLock().unlock();
                return bArr2;
            } catch (Throwable th) {
                throw new a02(th.toString());
            }
        } catch (Throwable th2) {
            reentrantReadWriteLock.readLock().unlock();
            throw th2;
        }
    }

    public final void e(byte[] bArr) throws a02 {
        if (bArr.length == 0) {
            throw new a02("wasmBytes is null or empty");
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.E;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (this.I) {
                throw new a02("pipeline closed");
            }
            this.G = (byte[]) bArr.clone();
            String strVmLastError = null;
            int i = -1;
            int i2 = 0;
            while (true) {
                long[] jArr = this.H;
                if (i2 >= jArr.length) {
                    break;
                }
                long j = jArr[i2];
                long j2 = this.D;
                if (j != 0) {
                    CoherenceBridge.vmDrop(j2, j);
                    this.H[i2] = 0;
                }
                long jVmCreate = CoherenceBridge.vmCreate(j2, this.G);
                if (jVmCreate == 0 && strVmLastError == null) {
                    strVmLastError = CoherenceBridge.vmLastError(j2);
                    i = i2;
                }
                this.H[i2] = jVmCreate;
                i2++;
            }
            if (strVmLastError == null) {
                reentrantReadWriteLock.writeLock().unlock();
                return;
            }
            throw new a02("create_vm failed on slot " + i + ": " + strVmLastError);
        } catch (Throwable th) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th;
        }
    }
}
