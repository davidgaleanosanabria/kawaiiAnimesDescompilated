package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u63 implements Executor {
    public static final u63 D;
    public static final /* synthetic */ u63[] E;

    static {
        u63 u63Var = new u63("INSTANCE", 0);
        D = u63Var;
        E = new u63[]{u63Var};
    }

    public static u63 valueOf(String str) {
        return (u63) Enum.valueOf(u63.class, str);
    }

    public static u63[] values() {
        return (u63[]) E.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
