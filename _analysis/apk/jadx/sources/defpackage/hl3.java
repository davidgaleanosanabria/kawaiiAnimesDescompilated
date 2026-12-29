package defpackage;

import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class hl3 extends SimpleFileVisitor {
    public final /* synthetic */ HashSet a;

    public hl3(HashSet hashSet) {
        this.a = hashSet;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        Path pathJ = gl3.j(obj);
        pathJ.getClass();
        basicFileAttributes.getClass();
        this.a.add(pathJ);
        return FileVisitResult.CONTINUE;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        Path pathJ = gl3.j(obj);
        pathJ.getClass();
        basicFileAttributes.getClass();
        Path parent = pathJ.getParent();
        if (parent != null) {
            this.a.add(parent);
        }
        return FileVisitResult.CONTINUE;
    }
}
