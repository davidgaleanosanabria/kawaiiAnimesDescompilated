package defpackage;

import android.database.SQLException;
import android.os.ConditionVariable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xp9 {
    public static final HashSet k = new HashSet();
    public final File a;
    public final bg1 b;
    public final fk0 c;
    public final b85 d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public long i;
    public if1 j;

    public xp9(File file, bg1 bg1Var, a0a a0aVar) {
        boolean zAdd;
        fk0 fk0Var = new fk0();
        fk0Var.D = new HashMap();
        fk0Var.E = new SparseArray();
        fk0Var.F = new SparseBooleanArray();
        fk0Var.G = new SparseBooleanArray();
        rh0 rh0Var = new rh0(a0aVar);
        File file2 = new File(file, "cached_content_index.exi");
        ca1 ca1Var = new ca1();
        ca1Var.E = null;
        ca1Var.F = null;
        ca1Var.G = new tk6(file2);
        fk0Var.H = rh0Var;
        fk0Var.I = ca1Var;
        b85 b85Var = new b85((Object) a0aVar, (byte) 1);
        synchronized (xp9.class) {
            zAdd = k.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            rj6.t(file, "Another SimpleCache instance uses the folder: ");
            throw null;
        }
        this.a = file;
        this.b = bg1Var;
        this.c = fk0Var;
        this.d = b85Var;
        this.e = new HashMap();
        this.f = new Random();
        this.g = bg1Var.e();
        this.h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new cp9(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void d(File file) throws if1 {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        c6c.t(str);
        throw new if1(str);
    }

    public final void a(yp9 yp9Var) {
        String str = yp9Var.D;
        this.c.D(str).c.add(yp9Var);
        this.i += yp9Var.F;
        ArrayList arrayList = (ArrayList) this.e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((bg1) arrayList.get(size)).a(this, yp9Var);
            }
        }
        this.b.a(this, yp9Var);
    }

    public final synchronized void b(String str, bi2 bi2Var) {
        c();
        fk0 fk0Var = this.c;
        xg1 xg1VarD = fk0Var.D(str);
        gu2 gu2Var = xg1VarD.e;
        gu2 gu2VarB = gu2Var.b(bi2Var);
        xg1VarD.e = gu2VarB;
        if (!gu2VarB.equals(gu2Var)) {
            ((yg1) fk0Var.H).i(xg1VarD);
        }
        try {
            this.c.T();
        } catch (IOException e) {
            throw new if1(e);
        }
    }

    public final synchronized void c() {
        if1 if1Var = this.j;
        if (if1Var != null) {
            throw if1Var;
        }
    }

    public final synchronized long e(long j, long j2, String str) {
        long j3;
        long j4 = j2 == -1 ? Long.MAX_VALUE : j2 + j;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        j3 = 0;
        while (j < j5) {
            long jF = f(j, j5 - j, str);
            if (jF > 0) {
                j3 += jF;
            } else {
                jF = -jF;
            }
            j += jF;
        }
        return j3;
    }

    public final synchronized long f(long j, long j2, String str) {
        xg1 xg1VarA;
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        xg1VarA = this.c.A(str);
        return xg1VarA != null ? xg1VarA.a(j, j2) : -j2;
    }

    public final synchronized TreeSet g(String str) {
        xg1 xg1VarA;
        xg1VarA = this.c.A(str);
        return (xg1VarA == null || xg1VarA.c.isEmpty()) ? new TreeSet() : new TreeSet((Collection) xg1VarA.c);
    }

    public final synchronized gu2 h(String str) {
        xg1 xg1VarA;
        xg1VarA = this.c.A(str);
        return xg1VarA != null ? xg1VarA.e : gu2.c;
    }

    public final synchronized HashSet i() {
        return new HashSet(((HashMap) this.c.D).keySet());
    }

    public final void j() {
        long jAbs;
        fk0 fk0Var = this.c;
        File file = this.a;
        if (!file.exists()) {
            try {
                d(file);
            } catch (if1 e) {
                this.j = e;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            c6c.t(str);
            this.j = new if1(str);
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                jAbs = -1;
                break;
            }
            File file2 = fileArrListFiles[i];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    jAbs = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    c6c.t("Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i++;
        }
        this.h = jAbs;
        if (jAbs == -1) {
            try {
                long jNextLong = new SecureRandom().nextLong();
                jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
                File file3 = new File(file, ll7.w(Long.toString(jAbs, 16), ".uid"));
                if (!file3.createNewFile()) {
                    vwb.g(file3, "Failed to create UID file: ");
                    jAbs = 0;
                }
                this.h = jAbs;
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + file;
                c6c.u(str2, e2);
                this.j = new if1(str2, e2);
                return;
            }
        }
        try {
            fk0Var.F(jAbs);
            b85 b85Var = this.d;
            if (b85Var != null) {
                b85Var.J(this.h);
                HashMap mapF = b85Var.F();
                l(file, true, fileArrListFiles, mapF);
                b85Var.N(mapF.keySet());
            } else {
                l(file, true, fileArrListFiles, null);
            }
            ecb it = k45.w(((HashMap) fk0Var.D).keySet()).iterator();
            while (it.hasNext()) {
                fk0Var.O((String) it.next());
            }
            try {
                fk0Var.T();
            } catch (IOException e3) {
                c6c.u("Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + file;
            c6c.u(str3, e4);
            this.j = new if1(str3, e4);
        }
    }

    public final synchronized boolean k(long j, String str) {
        xg1 xg1VarA;
        xg1VarA = this.c.A(str);
        return xg1VarA != null && xg1VarA.a(0L, j) >= j;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    public final void l(File file, boolean z, File[] fileArr, HashMap map) {
        cg1 cg1Var;
        long j;
        long j2;
        yp9 yp9VarA;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (!z) {
                if (map != null) {
                    cg1Var = (cg1) map.remove(name);
                } else {
                    cg1Var = null;
                }
                if (cg1Var != null) {
                    j = cg1Var.a;
                    j2 = cg1Var.b;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                yp9VarA = yp9.a(file2, j, j2, this.c);
                if (yp9VarA != null) {
                    a(yp9VarA);
                } else {
                    file2.delete();
                }
            } else if (name.indexOf(46) == -1) {
                l(file2, false, file2.listFiles(), map);
            } else if (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid")) {
                if (map != null) {
                    cg1Var = (cg1) map.remove(name);
                } else {
                    cg1Var = null;
                }
                if (cg1Var != null) {
                    j = cg1Var.a;
                    j2 = cg1Var.b;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                yp9VarA = yp9.a(file2, j, j2, this.c);
                if (yp9VarA != null) {
                    a(yp9VarA);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void m(yp9 yp9Var) {
        xg1 xg1VarA = this.c.A(yp9Var.D);
        xg1VarA.getClass();
        long j = yp9Var.E;
        ArrayList arrayList = xg1VarA.d;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((wg1) arrayList.get(i)).a == j) {
                arrayList.remove(i);
                this.c.O(xg1VarA.b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    public final synchronized void n(String str) {
        Iterator it = g(str).iterator();
        while (it.hasNext()) {
            o((yp9) it.next());
        }
    }

    public final void o(yp9 yp9Var) {
        String str = yp9Var.D;
        File file = yp9Var.H;
        fk0 fk0Var = this.c;
        xg1 xg1VarA = fk0Var.A(str);
        if (xg1VarA == null || !xg1VarA.c.remove(yp9Var)) {
            return;
        }
        if (file != null) {
            file.delete();
        }
        this.i -= yp9Var.F;
        b85 b85Var = this.d;
        if (b85Var != null) {
            file.getClass();
            String name = file.getName();
            try {
                ((String) b85Var.F).getClass();
                try {
                    ((a0a) b85Var.E).getWritableDatabase().delete((String) b85Var.F, "name = ?", new String[]{name});
                } catch (SQLException e) {
                    throw new wy1(e);
                }
            } catch (IOException unused) {
                hb6.u("Failed to remove file index entry for: ", name);
            }
        }
        fk0Var.O(xg1VarA.b);
        ArrayList arrayList = (ArrayList) this.e.get(yp9Var.D);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((bg1) arrayList.get(size)).b(this, yp9Var);
            }
        }
        this.b.b(this, yp9Var);
    }

    public final void p() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.c.D).values()).iterator();
        while (it.hasNext()) {
            for (yp9 yp9Var : ((xg1) it.next()).c) {
                File file = yp9Var.H;
                file.getClass();
                if (file.length() != yp9Var.F) {
                    arrayList.add(yp9Var);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            o((yp9) arrayList.get(i));
        }
    }

    public final synchronized yp9 q(long j, long j2, String str) {
        long j3;
        yp9 yp9VarB;
        c();
        xg1 xg1VarA = this.c.A(str);
        if (xg1VarA != null) {
            j3 = j;
            while (true) {
                yp9VarB = xg1VarA.b(j3, j2);
                if (!yp9VarB.G) {
                    break;
                }
                File file = yp9VarB.H;
                file.getClass();
                if (file.length() == yp9VarB.F) {
                    break;
                }
                p();
            }
        } else {
            j3 = j;
            yp9VarB = new yp9(str, j3, j2, -9223372036854775807L, null);
        }
        if (yp9VarB.G) {
            return r(str, yp9VarB);
        }
        xg1 xg1VarD = this.c.D(str);
        long j4 = yp9VarB.F;
        ArrayList arrayList = xg1VarD.d;
        for (int i = 0; i < arrayList.size(); i++) {
            wg1 wg1Var = (wg1) arrayList.get(i);
            long j5 = wg1Var.a;
            if (j5 <= j3) {
                long j6 = wg1Var.b;
                if (j6 == -1 || j5 + j6 > j3) {
                    return null;
                }
            } else {
                if (j4 == -1 || j3 + j4 > j5) {
                    return null;
                }
            }
        }
        arrayList.add(new wg1(j3, j4));
        return yp9VarB;
    }

    public final yp9 r(String str, yp9 yp9Var) {
        boolean z;
        File file;
        File file2 = yp9Var.H;
        if (!this.g) {
            return yp9Var;
        }
        file2.getClass();
        String name = file2.getName();
        long j = yp9Var.F;
        long jCurrentTimeMillis = System.currentTimeMillis();
        b85 b85Var = this.d;
        if (b85Var != null) {
            try {
                b85Var.Q(j, jCurrentTimeMillis, name);
            } catch (IOException unused) {
                jCurrentTimeMillis = jCurrentTimeMillis;
                c6c.R("Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        xg1 xg1VarA = this.c.A(str);
        xg1VarA.getClass();
        TreeSet treeSet = xg1VarA.c;
        i6c.z(treeSet.remove(yp9Var));
        file2.getClass();
        if (z) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileB = yp9.b(parentFile, xg1VarA.a, yp9Var.E, jCurrentTimeMillis);
            if (file2.renameTo(fileB)) {
                file = fileB;
            } else {
                c6c.R("Failed to rename " + file2 + " to " + fileB);
                file = file2;
            }
        } else {
            file = file2;
        }
        i6c.z(yp9Var.G);
        yp9 yp9Var2 = new yp9(yp9Var.D, yp9Var.E, yp9Var.F, jCurrentTimeMillis, file);
        treeSet.add(yp9Var2);
        ArrayList arrayList = (ArrayList) this.e.get(yp9Var.D);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((bg1) arrayList.get(size)).d(this, yp9Var, yp9Var2);
            }
        }
        this.b.d(this, yp9Var, yp9Var2);
        return yp9Var2;
    }
}
