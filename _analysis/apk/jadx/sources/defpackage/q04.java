package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q04 implements Closeable {
    public static final el5 D;
    public static final zq7 E;

    static {
        el5 el5Var;
        try {
            Class.forName("java.nio.file.Files");
            el5Var = new rb7();
        } catch (ClassNotFoundException unused) {
            el5Var = new el5();
        }
        D = el5Var;
        String str = zq7.E;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        E = ui4.f(property);
        ClassLoader classLoader = nv8.class.getClassLoader();
        classLoader.getClass();
        new nv8(classLoader);
    }

    public void b(zq7 zq7Var, zq7 zq7Var2) throws IOException {
        zq7Var2.getClass();
        if (zq7Var.toFile().renameTo(zq7Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + zq7Var + " to " + zq7Var2);
    }

    public final void d(zq7 zq7Var) throws IOException {
        aj0 aj0Var = new aj0();
        while (zq7Var != null && !l(zq7Var)) {
            aj0Var.addFirst(zq7Var);
            zq7Var = zq7Var.c();
        }
        Iterator<E> it = aj0Var.iterator();
        while (it.hasNext()) {
            e((zq7) it.next());
        }
    }

    public void e(zq7 zq7Var) throws IOException {
        zq7Var.getClass();
        throw new IOException(this + " is read-only");
    }

    public void i(zq7 zq7Var) {
        zq7Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = zq7Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        vwb.g(zq7Var, "failed to delete ");
    }

    public final void k(zq7 zq7Var) {
        zq7Var.getClass();
        i(zq7Var);
    }

    public final boolean l(zq7 zq7Var) {
        zq7Var.getClass();
        return q(zq7Var) != null;
    }

    public List m(zq7 zq7Var) throws IOException {
        File file = zq7Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                vwb.g(zq7Var, "failed to list ");
                return null;
            }
            bv2.n(zq7Var, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(zq7Var.e(str));
        }
        i02.b0(arrayList);
        return arrayList;
    }

    public final g04 n(zq7 zq7Var) throws FileNotFoundException {
        zq7Var.getClass();
        g04 g04VarQ = q(zq7Var);
        if (g04VarQ != null) {
            return g04VarQ;
        }
        bv2.n(zq7Var, "no such file: ");
        return null;
    }

    public g04 q(zq7 zq7Var) {
        zq7Var.getClass();
        File file = zq7Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new g04(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    public sj5 r(zq7 zq7Var) {
        return new sj5(new RandomAccessFile(zq7Var.toFile(), "r"));
    }

    public gr9 t(zq7 zq7Var, boolean z) {
        zq7Var.getClass();
        if (!z || !l(zq7Var)) {
            return new an7(new FileOutputStream(zq7Var.toFile(), false), new tna());
        }
        throw new IOException(zq7Var + " already exists.");
    }

    public jx9 v(zq7 zq7Var) {
        zq7Var.getClass();
        return new h85(new FileInputStream(zq7Var.toFile()), tna.d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
