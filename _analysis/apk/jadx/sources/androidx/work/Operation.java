package androidx.work;

import defpackage.gb6;
import defpackage.gc6;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface Operation {
    public static final State.IN_PROGRESS IN_PROGRESS;
    public static final State.SUCCESS SUCCESS;

    static {
        int i = 0;
        SUCCESS = new State.SUCCESS(i);
        IN_PROGRESS = new State.IN_PROGRESS(i);
    }

    gb6 getResult();

    gc6 getState();

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    public static abstract class State {

        /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
        public static final class FAILURE extends State {
            private final Throwable mThrowable;

            public FAILURE(Throwable th) {
                this.mThrowable = th;
            }

            public Throwable getThrowable() {
                return this.mThrowable;
            }

            public String toString() {
                return "FAILURE (" + this.mThrowable.getMessage() + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
        public static final class IN_PROGRESS extends State {
            public /* synthetic */ IN_PROGRESS(int i) {
                this();
            }

            public String toString() {
                return "IN_PROGRESS";
            }

            private IN_PROGRESS() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
        public static final class SUCCESS extends State {
            public /* synthetic */ SUCCESS(int i) {
                this();
            }

            public String toString() {
                return "SUCCESS";
            }

            private SUCCESS() {
            }
        }
    }
}
