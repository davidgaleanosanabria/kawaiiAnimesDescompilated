package defpackage;

import java.nio.channels.ServerSocketChannel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gf5 {
    public static final boolean a;

    static {
        boolean z;
        try {
            Class.forName("java.net.StandardSocketOptions");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
    }

    public static final void a(ServerSocketChannel serverSocketChannel, uw9 uw9Var) {
    }
}
