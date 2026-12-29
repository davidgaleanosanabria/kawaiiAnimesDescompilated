package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mj6 {
    public static final boolean a;

    static {
        boolean z;
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
    }
}
