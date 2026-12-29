package defpackage;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gc6 {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private w29 mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    public gc6() {
        this.mDataLock = new Object();
        this.mObservers = new w29();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new cc6((Object) this, (byte) 0);
        this.mData = obj;
        this.mVersion = -1;
    }

    public static void assertMainThread(String str) {
        ox2 ox2Var = oi0.S().g;
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        fi3.n(dl4.n("Cannot invoke ", str, " on a background thread"));
    }

    public final void a(fc6 fc6Var) {
        if (fc6Var.E) {
            if (!fc6Var.d()) {
                fc6Var.a(false);
                return;
            }
            int i = fc6Var.F;
            int i2 = this.mVersion;
            if (i >= i2) {
                return;
            }
            fc6Var.F = i2;
            fc6Var.D.onChanged(this.mData);
        }
    }

    public void changeActiveCounter(int i) {
        int i2 = this.mActiveCount;
        this.mActiveCount = i + i2;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i3 = this.mActiveCount;
                if (i2 == i3) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    onActive();
                } else if (z2) {
                    onInactive();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.mChangingActiveState = false;
                throw th;
            }
        }
    }

    public void dispatchingValue(fc6 fc6Var) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (fc6Var != null) {
                a(fc6Var);
                fc6Var = null;
            } else {
                w29 w29Var = this.mObservers;
                w29Var.getClass();
                u29 u29Var = new u29(w29Var);
                w29Var.F.put(u29Var, Boolean.FALSE);
                while (u29Var.hasNext()) {
                    a((fc6) ((Map.Entry) u29Var.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public Object getValue() {
        Object obj = this.mData;
        if (obj != NOT_SET) {
            return obj;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.G > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(b96 b96Var, kg7 kg7Var) {
        assertMainThread("observe");
        if (((e96) b96Var.getLifecycle()).i != v76.D) {
            ec6 ec6Var = new ec6(this, b96Var, kg7Var);
            fc6 fc6Var = (fc6) this.mObservers.e(kg7Var, ec6Var);
            if (fc6Var == null) {
                b96Var.getLifecycle().a(ec6Var);
            } else {
                if (fc6Var.c(b96Var)) {
                    return;
                }
                fi3.j("Cannot add the same observer with different lifecycles");
            }
        }
    }

    public void observeForever(kg7 kg7Var) {
        assertMainThread("observeForever");
        dc6 dc6Var = new dc6(this, kg7Var);
        fc6 fc6Var = (fc6) this.mObservers.e(kg7Var, dc6Var);
        if (fc6Var instanceof ec6) {
            fi3.j("Cannot add the same observer with different lifecycles");
        } else {
            if (fc6Var != null) {
                return;
            }
            dc6Var.a(true);
        }
    }

    public void postValue(Object obj) {
        boolean z;
        synchronized (this.mDataLock) {
            z = this.mPendingData == NOT_SET;
            this.mPendingData = obj;
        }
        if (z) {
            oi0.S().T(this.mPostValueRunnable);
        }
    }

    public void removeObserver(kg7 kg7Var) {
        Object obj;
        assertMainThread("removeObserver");
        w29 w29Var = this.mObservers;
        WeakHashMap weakHashMap = w29Var.F;
        t29 t29Var = w29Var.D;
        while (true) {
            obj = null;
            if (t29Var == null) {
                break;
            }
            if (t29Var.D.equals(kg7Var)) {
                w29Var.G--;
                if (!weakHashMap.isEmpty()) {
                    Iterator it = weakHashMap.keySet().iterator();
                    while (it.hasNext()) {
                        ((v29) it.next()).a(t29Var);
                    }
                }
                t29 t29Var2 = t29Var.G;
                t29 t29Var3 = t29Var.F;
                if (t29Var2 != null) {
                    t29Var2.F = t29Var3;
                } else {
                    w29Var.D = t29Var3;
                }
                t29 t29Var4 = t29Var.F;
                if (t29Var4 != null) {
                    t29Var4.G = t29Var2;
                } else {
                    w29Var.E = t29Var2;
                }
                t29Var.F = null;
                t29Var.G = null;
                obj = t29Var.E;
                break;
            }
            t29Var = t29Var.F;
        }
        fc6 fc6Var = (fc6) obj;
        if (fc6Var == null) {
            return;
        }
        fc6Var.b();
        fc6Var.a(false);
    }

    public void removeObservers(b96 b96Var) {
        assertMainThread("removeObservers");
        Iterator it = this.mObservers.iterator();
        while (true) {
            s29 s29Var = (s29) it;
            if (!s29Var.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) s29Var.next();
            if (((fc6) entry.getValue()).c(b96Var)) {
                removeObserver((kg7) entry.getKey());
            }
        }
    }

    public void setValue(Object obj) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = obj;
        dispatchingValue(null);
    }

    public void onActive() {
    }

    public void onInactive() {
    }

    public gc6(Object obj) {
        this.mDataLock = new Object();
        this.mObservers = new w29();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new cc6((Object) this, (byte) 0);
        this.mData = obj;
        this.mVersion = 0;
    }
}
