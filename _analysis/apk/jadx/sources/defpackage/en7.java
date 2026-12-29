package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Collections;
import java.util.Enumeration;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class en7 extends URLClassLoader {
    public final ClassLoader D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en7(URL[] urlArr, ClassLoader classLoader) {
        super(urlArr, null);
        urlArr.getClass();
        this.D = classLoader;
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public final Class findClass(String str) throws ClassNotFoundException {
        str.getClass();
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass != null) {
            return clsFindLoadedClass;
        }
        try {
            Class<?> clsFindClass = super.findClass(str);
            clsFindClass.getClass();
            return clsFindClass;
        } catch (ClassNotFoundException unused) {
            Class<?> clsLoadClass = this.D.loadClass(str);
            clsLoadClass.getClass();
            return clsLoadClass;
        }
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public final URL findResource(String str) {
        return null;
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public final Enumeration findResources(String str) {
        Enumeration enumerationEmptyEnumeration = Collections.emptyEnumeration();
        enumerationEmptyEnumeration.getClass();
        return enumerationEmptyEnumeration;
    }

    @Override // java.lang.ClassLoader
    public final URL getResource(String str) {
        return this.D.getResource(str);
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public final InputStream getResourceAsStream(String str) {
        return this.D.getResourceAsStream(str);
    }

    @Override // java.lang.ClassLoader
    public final Enumeration getResources(String str) throws IOException {
        Enumeration<URL> resources = this.D.getResources(str);
        resources.getClass();
        return resources;
    }
}
