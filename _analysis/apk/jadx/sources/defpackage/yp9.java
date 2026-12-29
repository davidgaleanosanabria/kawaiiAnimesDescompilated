package defpackage;

import android.util.SparseArray;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yp9 implements Comparable {
    public static final Pattern J = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    public static final Pattern K = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    public static final Pattern L = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);
    public final String D;
    public final long E;
    public final long F;
    public final boolean G;
    public final File H;
    public final long I;

    public yp9(String str, long j, long j2, long j3, File file) {
        this.D = str;
        this.E = j;
        this.F = j2;
        this.G = file != null;
        this.H = file;
        this.I = j3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009d A[PHI: r2
  0x009d: PHI (r2v15 java.util.regex.Matcher) = (r2v10 java.util.regex.Matcher), (r2v8 java.util.regex.Matcher) binds: [B:24:0x0093, B:21:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    public static yp9 a(File file, long j, long j2, fk0 fk0Var) {
        File file2;
        long j3;
        String strGroup;
        File fileB;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            String name2 = file.getName();
            Matcher matcher = K.matcher(name2);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                strGroup.getClass();
                String str = iib.a;
                int length = strGroup.length();
                int iEnd = 0;
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    if (strGroup.charAt(i2) == '%') {
                        i++;
                    }
                }
                if (i != 0) {
                    int i3 = length - (i << 1);
                    StringBuilder sb = new StringBuilder(i3);
                    Matcher matcher2 = iib.d.matcher(strGroup);
                    while (i > 0 && matcher2.find()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        char c = (char) Integer.parseInt(strGroup2, 16);
                        sb.append((CharSequence) strGroup, iEnd, matcher2.start());
                        sb.append(c);
                        iEnd = matcher2.end();
                        i--;
                    }
                    if (iEnd < length) {
                        sb.append((CharSequence) strGroup, iEnd, length);
                    }
                    if (sb.length() == i3) {
                        strGroup = sb.toString();
                    } else {
                        strGroup = null;
                    }
                }
            } else {
                matcher = J.matcher(name2);
                if (matcher.matches()) {
                    strGroup = matcher.group(1);
                    strGroup.getClass();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup != null) {
                File parentFile = file.getParentFile();
                parentFile.getClass();
                int i4 = fk0Var.D(strGroup).a;
                String strGroup3 = matcher.group(2);
                strGroup3.getClass();
                long j4 = Long.parseLong(strGroup3);
                String strGroup4 = matcher.group(3);
                strGroup4.getClass();
                fileB = b(parentFile, i4, j4, Long.parseLong(strGroup4));
                if (!file.renameTo(fileB)) {
                    fileB = null;
                }
            } else {
                fileB = null;
            }
            if (fileB != null) {
                file2 = fileB;
                name = fileB.getName();
            }
            return null;
        }
        file2 = file;
        Matcher matcher3 = L.matcher(name);
        if (matcher3.matches()) {
            String strGroup5 = matcher3.group(1);
            strGroup5.getClass();
            String str2 = (String) ((SparseArray) fk0Var.E).get(Integer.parseInt(strGroup5));
            if (str2 != null) {
                long length2 = j == -1 ? file2.length() : j;
                if (length2 != 0) {
                    String strGroup6 = matcher3.group(2);
                    strGroup6.getClass();
                    long j5 = Long.parseLong(strGroup6);
                    if (j2 == -9223372036854775807L) {
                        String strGroup7 = matcher3.group(3);
                        strGroup7.getClass();
                        j3 = Long.parseLong(strGroup7);
                    } else {
                        j3 = j2;
                    }
                    return new yp9(str2, j5, length2, j3, file2);
                }
            }
        }
        return null;
    }

    public static File b(File file, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(".");
        sb.append(j);
        sb.append(".");
        return new File(file, dl4.j(j2, ".v3.exo", sb));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        yp9 yp9Var = (yp9) obj;
        String str = yp9Var.D;
        String str2 = this.D;
        if (!str2.equals(str)) {
            return str2.compareTo(yp9Var.D);
        }
        long j = this.E - yp9Var.E;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.E);
        sb.append(", ");
        return dl4.j(this.F, "]", sb);
    }
}
