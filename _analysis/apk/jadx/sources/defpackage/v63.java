package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class v63 implements Executor {
    public static final v63 D;
    public static final /* synthetic */ v63[] E;

    static {
        v63 v63Var = new v63("INSTANCE", 0);
        D = v63Var;
        E = new v63[]{v63Var};
    }

    public static v63 valueOf(String str) {
        return (v63) Enum.valueOf(v63.class, str);
    }

    public static v63[] values() {
        return (v63[]) E.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
