package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class fn7 extends ClassLoader implements Closeable {
    public final en7 D;

    public fn7(ArrayList arrayList, ClassLoader classLoader) {
        super(classLoader);
        URL[] urlArr = (URL[]) arrayList.toArray(new URL[0]);
        ClassLoader parent = getParent();
        parent.getClass();
        this.D = new en7(urlArr, parent);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.D.close();
    }

    @Override // java.lang.ClassLoader
    public final synchronized Class loadClass(String str, boolean z) {
        Class clsLoadClass;
        try {
            str.getClass();
            try {
                clsLoadClass = this.D.findClass(str);
            } catch (ClassNotFoundException unused) {
                clsLoadClass = super.loadClass(str, z);
                clsLoadClass.getClass();
            }
        } catch (Throwable th) {
            throw th;
        }
        return clsLoadClass;
    }
}
