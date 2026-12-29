package com.unity3d.coherence;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import defpackage.l24;
import defpackage.ll7;
import defpackage.rz1;
import defpackage.s1;
import defpackage.yz1;
import defpackage.zz1;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
final class Coherence {
    private static final String BLOB_SUBDIR = "unity_coherence_blobs";
    private static final int BLOB_TIER_CACHE = 0;
    private static final int BLOB_TIER_DURABLE = 1;
    private static final Map<String, Object> CLASS_CACHE;
    static final int MAX_EXPR_BYTES = 4096;
    static final int MAX_LETS = 16;
    static final int MAX_LISTING_BYTES = 32768;
    static final int MAX_PATH_SEGMENTS = 32;
    private static final Map<zz1, Object> MEMBER_CACHE;
    private static final Object NEG;
    private static final int RESOLUTION_CACHE_MAX = 512;
    private static final Set<String> SETTINGS_GETTERS;
    private static final Set<String> SETTINGS_ROOTS;
    private static volatile String sGpuModel;
    static volatile boolean sResolutionCacheEnabled;
    private final ApplicationInfo applicationInfo;
    private volatile Intent batteryIntent;
    private final Object blobLock = new Object();
    private final Context context;
    private final String installerPackage;
    private final PackageInfo packageInfo;
    private final SharedPreferences prefs;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("android.provider.Settings$Global");
        hashSet.add("android.provider.Settings$Secure");
        hashSet.add("android.provider.Settings$System");
        SETTINGS_ROOTS = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.addAll(Arrays.asList("getInt", "getString", "getFloat", "getLong"));
        SETTINGS_GETTERS = Collections.unmodifiableSet(hashSet2);
        NEG = new Object();
        sResolutionCacheEnabled = true;
        CLASS_CACHE = boundedLru(RESOLUTION_CACHE_MAX);
        MEMBER_CACHE = boundedLru(RESOLUTION_CACHE_MAX);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:20:0x003a
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public Coherence(android.content.Context r7, android.content.SharedPreferences r8) {
        /*
            r6 = this;
            r6.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r6.blobLock = r0
            r6.context = r7
            r6.prefs = r8
            r8 = 0
            android.content.pm.PackageManager r0 = r7.getPackageManager()     // Catch: java.lang.Exception -> L38
            java.lang.String r1 = r7.getPackageName()     // Catch: java.lang.Exception -> L38
            r2 = 0
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r1, r2)     // Catch: java.lang.Exception -> L38
            android.content.pm.ApplicationInfo r2 = r0.getApplicationInfo(r1, r2)     // Catch: java.lang.Exception -> L36
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L3a
            r5 = 30
            if (r4 < r5) goto L31
            android.content.pm.InstallSourceInfo r0 = defpackage.g5.f(r0, r1)     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L3a
            java.lang.String r0 = defpackage.g5.k(r0)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L31:
            java.lang.String r0 = r0.getInstallerPackageName(r1)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L36:
            r2 = r8
            goto L3a
        L38:
            r2 = r8
            r3 = r2
        L3a:
            r0 = r8
        L3b:
            r6.packageInfo = r3
            r6.applicationInfo = r2
            r6.installerPackage = r0
            com.unity3d.coherence.a r0 = new com.unity3d.coherence.a     // Catch: java.lang.Exception -> L51
            r0.<init>(r6)     // Catch: java.lang.Exception -> L51
            android.content.IntentFilter r1 = new android.content.IntentFilter     // Catch: java.lang.Exception -> L51
            java.lang.String r2 = "android.intent.action.BATTERY_CHANGED"
            r1.<init>(r2)     // Catch: java.lang.Exception -> L51
            android.content.Intent r8 = r7.registerReceiver(r0, r1)     // Catch: java.lang.Exception -> L51
        L51:
            r6.batteryIntent = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.Coherence.<init>(android.content.Context, android.content.SharedPreferences):void");
    }

    private static void appendVarint(ByteArrayOutputStream byteArrayOutputStream, long j) {
        while (((-128) & j) != 0) {
            byteArrayOutputStream.write((int) ((127 & j) | 128));
            j >>>= 7;
        }
        byteArrayOutputStream.write((int) (j & 127));
    }

    private static int assignabilityScore(Class<?> cls, Object obj) {
        if (obj == null) {
            return cls.isPrimitive() ? -1 : 1;
        }
        if (obj instanceof String) {
            if (cls == String.class) {
                return 100;
            }
            if (cls == CharSequence.class) {
                return 60;
            }
            return cls == Object.class ? 40 : -1;
        }
        if (!(obj instanceof Long)) {
            if (!(obj instanceof Boolean)) {
                if (cls.isInstance(obj)) {
                    return cls == obj.getClass() ? 100 : 50;
                }
                return -1;
            }
            if (cls == Boolean.TYPE || cls == Boolean.class) {
                return 100;
            }
            return cls == Object.class ? 40 : -1;
        }
        long jLongValue = ((Long) obj).longValue();
        if (cls == Long.TYPE || cls == Long.class) {
            return 100;
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return (jLongValue < -2147483648L || jLongValue > 2147483647L) ? -1 : 90;
        }
        if (cls == Short.TYPE || cls == Short.class) {
            return (jLongValue < -32768 || jLongValue > 32767) ? -1 : 80;
        }
        if (cls == Byte.TYPE || cls == Byte.class) {
            return (jLongValue < -128 || jLongValue > 127) ? -1 : 70;
        }
        if (cls == Double.TYPE || cls == Double.class) {
            return 60;
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return 55;
        }
        if (cls == Number.class) {
            return 50;
        }
        return cls == Object.class ? 40 : -1;
    }

    private static boolean atomicReplace(File file, File file2) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                return true;
            } catch (IOException | UnsupportedOperationException unused) {
            }
        }
        if (file.renameTo(file2)) {
            return true;
        }
        if (file2.exists() && file2.delete()) {
            return file.renameTo(file2);
        }
        return false;
    }

    private File blobBaseDir(int i) {
        File cacheDir;
        if (i == 0) {
            cacheDir = this.context.getCacheDir();
        } else {
            if (i != 1) {
                return null;
            }
            cacheDir = this.context.getFilesDir();
        }
        if (cacheDir == null) {
            return null;
        }
        File file = new File(cacheDir, BLOB_SUBDIR);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    private File blobFile(int i, String str) {
        File fileBlobBaseDir = blobBaseDir(i);
        if (fileBlobBaseDir == null || str == null || str.isEmpty()) {
            return null;
        }
        return new File(fileBlobBaseDir, blobFilenameForKey(str));
    }

    private static String blobFilenameForKey(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bArrDigest.length << 1);
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Integer.valueOf(b & 255)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            l24.o("SHA-256 unavailable", e);
            return null;
        }
    }

    private static <K, V> Map<K, V> boundedLru(int i) {
        return Collections.synchronizedMap(new yz1(i));
    }

    private static Class<?> cachedForName(String str) {
        Class<?> cls = null;
        if (!sResolutionCacheEnabled) {
            try {
                return Class.forName(str, false, Coherence.class.getClassLoader());
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
        Object obj = CLASS_CACHE.get(str);
        if (obj != null) {
            if (obj == NEG) {
                return null;
            }
            return (Class) obj;
        }
        try {
            cls = Class.forName(str, false, Coherence.class.getClassLoader());
        } catch (ClassNotFoundException unused2) {
        }
        CLASS_CACHE.put(str, cls == null ? NEG : cls);
        return cls;
    }

    public static void clearResolutionCachesForTest() {
        CLASS_CACHE.clear();
        MEMBER_CACHE.clear();
    }

    private static Object[] coerceArgs(Class<?>[] clsArr, List<Object> list) {
        Object[] objArr = new Object[clsArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            Object obj = list.get(i);
            Class<?> cls = clsArr[i];
            if (obj == null) {
                if (cls.isPrimitive()) {
                    return null;
                }
                objArr[i] = null;
            } else if (obj instanceof Long) {
                long jLongValue = ((Long) obj).longValue();
                if (cls == Integer.TYPE || cls == Integer.class) {
                    objArr[i] = Integer.valueOf((int) jLongValue);
                } else if (cls == Short.TYPE || cls == Short.class) {
                    objArr[i] = Short.valueOf((short) jLongValue);
                } else if (cls == Byte.TYPE || cls == Byte.class) {
                    objArr[i] = Byte.valueOf((byte) jLongValue);
                } else if (cls == Float.TYPE || cls == Float.class) {
                    objArr[i] = Float.valueOf(jLongValue);
                } else if (cls == Double.TYPE || cls == Double.class) {
                    objArr[i] = Double.valueOf(jLongValue);
                } else {
                    objArr[i] = obj;
                }
            } else {
                objArr[i] = obj;
            }
        }
        return objArr;
    }

    private Object dispatchSegment(Object obj, String str) {
        int iIndexOf = str.indexOf(40);
        if (iIndexOf == -1) {
            return resolveFieldOrZeroArgMethod(obj, str);
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strExtractStringArg = extractStringArg(str);
        if (strExtractStringArg == null) {
            return null;
        }
        return resolveMethodWithStringArg(obj, strSubstring, strExtractStringArg);
    }

    private Object dispatchSegmentV2(Object obj, String str, Map<String, Object> map) {
        List<Object> andEvalArgs;
        int iIndexOf = str.indexOf(40);
        if (iIndexOf == -1) {
            return resolveFieldOrZeroArgMethod(obj, str);
        }
        String strSubstring = str.substring(0, iIndexOf);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iLastIndexOf >= iIndexOf && (andEvalArgs = parseAndEvalArgs(str.substring(iIndexOf + 1, iLastIndexOf), map)) != null) {
            return resolveMethodWithArgs(obj, strSubstring, andEvalArgs);
        }
        return null;
    }

    private static byte[] encodeRepeatedInt32(int i, List<Integer> list) {
        if (list.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            appendVarint(byteArrayOutputStream, ((long) it.next().intValue()) & 4294967295L);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        appendVarint(byteArrayOutputStream2, (((long) i) << 3) | 2);
        appendVarint(byteArrayOutputStream2, byteArray.length);
        byteArrayOutputStream2.write(byteArray, 0, byteArray.length);
        return byteArrayOutputStream2.toByteArray();
    }

    private static byte[] encodeRepeatedString(int i, List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        long j = (((long) i) << 3) | 2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            byte[] bytes = it.next().getBytes(StandardCharsets.UTF_8);
            appendVarint(byteArrayOutputStream, j);
            appendVarint(byteArrayOutputStream, bytes.length);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length > 0) {
            return byteArray;
        }
        return null;
    }

    private Object evalSingleArgInside(String str, Map<String, Object> map) {
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iIndexOf == -1 || iLastIndexOf < iIndexOf) {
            return null;
        }
        return evaluateExpr(str.substring(iIndexOf + 1, iLastIndexOf), map);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00da, code lost:
    
        if (r1 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x010b, code lost:
    
        if (r2 == false) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object evaluateExpr(java.lang.String r9, java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.Coherence.evaluateExpr(java.lang.String, java.util.Map):java.lang.Object");
    }

    public static String extractStringArg(String str) {
        int i;
        char cCharAt;
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iIndexOf != -1 && iLastIndexOf != -1 && iLastIndexOf >= iIndexOf) {
            String strTrim = str.substring(iIndexOf + 1, iLastIndexOf).trim();
            if (strTrim.length() >= 2 && strTrim.startsWith("\"") && strTrim.endsWith("\"")) {
                String strSubstring = strTrim.substring(1, strTrim.length() - 1);
                StringBuilder sb = new StringBuilder(strSubstring.length());
                int i2 = 0;
                while (i2 < strSubstring.length()) {
                    char cCharAt2 = strSubstring.charAt(i2);
                    if (cCharAt2 == '\\' && (i = i2 + 1) < strSubstring.length() && ((cCharAt = strSubstring.charAt(i)) == '\"' || cCharAt == '\\')) {
                        sb.append(cCharAt);
                        i2 = i;
                    } else {
                        sb.append(cCharAt2);
                    }
                    i2++;
                }
                return sb.toString();
            }
        }
        return null;
    }

    private HttpResult httpExecute(String str, String str2, String str3, byte[] bArr) throws Throwable {
        HttpURLConnection httpURLConnection;
        Throwable th;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection.setRequestMethod(str);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(30000);
                if (str3 != null) {
                    for (String str4 : str3.split("\r\n")) {
                        int iIndexOf = str4.indexOf(58);
                        if (iIndexOf > 0) {
                            httpURLConnection.setRequestProperty(str4.substring(0, iIndexOf).trim(), str4.substring(iIndexOf + 1).trim());
                        }
                    }
                }
                if (bArr != null && bArr.length > 0) {
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArr);
                        outputStream.close();
                    } catch (Throwable th2) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                HttpResult httpResult = new HttpResult();
                int responseCode = httpURLConnection.getResponseCode();
                httpResult.status = responseCode;
                InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                if (errorStream != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr2 = new byte[MAX_EXPR_BYTES];
                            while (true) {
                                int i = errorStream.read(bArr2);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i);
                                errorStream.close();
                                throw th;
                            }
                            httpResult.body = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            errorStream.close();
                        } catch (Throwable th4) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        errorStream.close();
                        throw th6;
                    }
                }
                httpURLConnection.disconnect();
                return httpResult;
            } catch (IOException unused) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return null;
            } catch (Throwable th7) {
                th = th7;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException unused2) {
            httpURLConnection = null;
        } catch (Throwable th8) {
            httpURLConnection = null;
            th = th8;
        }
    }

    private static Object invokeBestOverload(Class<?> cls, String str, List<Object> list, Object obj) {
        int iMatchSpecificity;
        int i = Integer.MIN_VALUE;
        Method method = null;
        boolean z = false;
        for (Method method2 : cls.getMethods()) {
            if (method2.getName().equals(str)) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                if (parameterTypes.length == list.size() && (iMatchSpecificity = matchSpecificity(parameterTypes, list)) >= 0) {
                    if (iMatchSpecificity > i) {
                        z = false;
                        method = method2;
                        i = iMatchSpecificity;
                    } else if (iMatchSpecificity == i) {
                        z = true;
                    }
                }
            }
        }
        if (method != null && !z) {
            try {
                Object[] objArrCoerceArgs = coerceArgs(method.getParameterTypes(), list);
                if (objArrCoerceArgs == null) {
                    return null;
                }
                return method.invoke(obj, objArrCoerceArgs);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return null;
    }

    private static boolean isBalancedOuterParen(String str) {
        if (str.length() < 2) {
            return false;
        }
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (cCharAt == '\\') {
                    z = true;
                } else if (cCharAt == '\"') {
                    z2 = false;
                }
            } else if (cCharAt == '\"') {
                z2 = true;
            } else if (cCharAt == '(') {
                i++;
            } else if (cCharAt == ')' && (i = i - 1) == 0 && i2 < str.length() - 1) {
                return false;
            }
        }
        return i == 0;
    }

    private static boolean isValidIdent(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLetter(cCharAt) && cCharAt != '_') {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            char cCharAt2 = str.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt2) && cCharAt2 != '_' && cCharAt2 != '$') {
                return false;
            }
        }
        return true;
    }

    private static String join(List<String> list, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = i; i3 < i2; i3++) {
            if (i3 > i) {
                sb.append('.');
            }
            sb.append(list.get(i3));
        }
        return sb.toString();
    }

    private static boolean looksLikeInt(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        int i = str.charAt(0) == '-' ? 1 : 0;
        if (i >= str.length()) {
            return false;
        }
        while (i < str.length()) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
            i++;
        }
        return true;
    }

    private static Object lookupFieldOrZeroArgMethod(Class<?> cls, String str) {
        try {
            return cls.getField(str);
        } catch (NoSuchFieldException unused) {
            try {
                return cls.getMethod(str, null);
            } catch (NoSuchMethodException unused2) {
                return NEG;
            }
        }
    }

    private static int matchSpecificity(Class<?>[] clsArr, List<Object> list) {
        int i = 0;
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            int iAssignabilityScore = assignabilityScore(clsArr[i2], list.get(i2));
            if (iAssignabilityScore < 0) {
                return -1;
            }
            i += iAssignabilityScore;
        }
        return i;
    }

    private static String methodDescriptor(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        sb.append('(');
        Class<?>[] parameterTypes = method.getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(s1.COMMA);
            }
            sb.append(parameterTypes[i].getName());
        }
        sb.append("):");
        sb.append(method.getReturnType().getName());
        return sb.toString();
    }

    private List<Object> parseAndEvalArgs(String str, Map<String, Object> map) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List<String> listSplitOnTopLevel = splitOnTopLevel(s1.COMMA, strTrim, false);
        ArrayList arrayList = new ArrayList(listSplitOnTopLevel.size());
        Iterator<String> it = listSplitOnTopLevel.iterator();
        while (it.hasNext()) {
            String strTrim2 = it.next().trim();
            int i = topLevelLabelColonIdx(strTrim2);
            if (i > 0 && isValidIdent(strTrim2.substring(0, i).trim())) {
                strTrim2 = strTrim2.substring(i + 1).trim();
            }
            arrayList.add(evaluateExpr(strTrim2, map));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    public static String parseStringLiteral(String str) {
        int i;
        StringBuilder sb = new StringBuilder(str.length() - 2);
        int length = str.length() - 1;
        int i2 = 1;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\\' || (i = i2 + 1) >= length) {
                sb.append(cCharAt);
            } else {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == '\"') {
                    sb.append(s1.STRING);
                } else if (cCharAt2 == '0') {
                    sb.append((char) 0);
                } else if (cCharAt2 == '\\') {
                    sb.append(s1.STRING_ESC);
                } else if (cCharAt2 == 'n') {
                    sb.append('\n');
                } else if (cCharAt2 == 'r') {
                    sb.append('\r');
                } else if (cCharAt2 == 't') {
                    sb.append('\t');
                } else {
                    sb.append(cCharAt);
                }
                i2 = i;
            }
            i2++;
        }
        return sb.toString();
    }

    private static String queryGlRenderer() {
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        EGLDisplay eGLDisplayEglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
        EGLSurface eGLSurfaceEglGetCurrentSurface = EGL14.eglGetCurrentSurface(12377);
        EGLSurface eGLSurfaceEglGetCurrentSurface2 = EGL14.eglGetCurrentSurface(12378);
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        String str = "";
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            return "";
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return "";
        }
        try {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            if (EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] != 0) {
                EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                    try {
                        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
                        if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                            try {
                                EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                                String strGlGetString = GLES20.glGetString(7937);
                                str = strGlGetString != null ? strGlGetString : "";
                                if (eGLContextEglGetCurrentContext == EGL14.EGL_NO_CONTEXT || eGLDisplayEglGetCurrentDisplay == EGL14.EGL_NO_DISPLAY) {
                                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                                    EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                                } else {
                                    EGL14.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurfaceEglGetCurrentSurface, eGLSurfaceEglGetCurrentSurface2, eGLContextEglGetCurrentContext);
                                }
                                EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                            } catch (Throwable th) {
                                if (eGLContextEglGetCurrentContext == EGL14.EGL_NO_CONTEXT || eGLDisplayEglGetCurrentDisplay == EGL14.EGL_NO_DISPLAY) {
                                    EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                                    EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                                } else {
                                    EGL14.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurfaceEglGetCurrentSurface, eGLSurfaceEglGetCurrentSurface2, eGLContextEglGetCurrentContext);
                                }
                                EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                throw th;
                            }
                        }
                        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                    } catch (Throwable th2) {
                        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                        throw th2;
                    }
                }
            }
            EGL14.eglTerminate(eGLDisplayEglGetDisplay);
            return str;
        } catch (Throwable th3) {
            EGL14.eglTerminate(eGLDisplayEglGetDisplay);
            throw th3;
        }
    }

    public static Object resolveFieldOrZeroArgMethod(Object obj, String str) {
        Class<?> cls;
        Object objLookupFieldOrZeroArgMethod;
        if (obj instanceof Class) {
            cls = (Class) obj;
            obj = null;
        } else {
            cls = obj.getClass();
        }
        if (g.a(cls, str)) {
            return null;
        }
        if (sResolutionCacheEnabled) {
            zz1 zz1Var = new zz1(cls, str);
            Map<zz1, Object> map = MEMBER_CACHE;
            Object obj2 = map.get(zz1Var);
            if (obj2 == null) {
                objLookupFieldOrZeroArgMethod = lookupFieldOrZeroArgMethod(cls, str);
                map.put(zz1Var, objLookupFieldOrZeroArgMethod);
            } else {
                objLookupFieldOrZeroArgMethod = obj2;
            }
        } else {
            objLookupFieldOrZeroArgMethod = lookupFieldOrZeroArgMethod(cls, str);
        }
        if (objLookupFieldOrZeroArgMethod == NEG) {
            return null;
        }
        try {
            return objLookupFieldOrZeroArgMethod instanceof Field ? ((Field) objLookupFieldOrZeroArgMethod).get(obj) : ((Method) objLookupFieldOrZeroArgMethod).invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    private Object resolveMethodWithArgs(Object obj, String str, List<Object> list) {
        Class<?> cls;
        if (obj instanceof Class) {
            cls = (Class) obj;
            obj = null;
        } else {
            cls = obj.getClass();
        }
        if (g.a(cls, str)) {
            return null;
        }
        if (obj == null && SETTINGS_ROOTS.contains(cls.getName()) && SETTINGS_GETTERS.contains(str) && (list.isEmpty() || !(list.get(0) instanceof ContentResolver))) {
            ArrayList arrayList = new ArrayList(list.size() + 1);
            arrayList.add(this.context.getContentResolver());
            arrayList.addAll(list);
            Object objInvokeBestOverload = invokeBestOverload(cls, str, arrayList, null);
            if (objInvokeBestOverload != null) {
                return objInvokeBestOverload;
            }
        }
        return invokeBestOverload(cls, str, list, obj);
    }

    private Object resolveMethodWithStringArg(Object obj, String str, String str2) {
        Class<?> cls;
        Object method;
        Object method2;
        if (obj instanceof Class) {
            cls = (Class) obj;
            obj = null;
        } else {
            cls = obj.getClass();
        }
        if (g.a(cls, str)) {
            return null;
        }
        if (obj == null && SETTINGS_ROOTS.contains(cls.getName()) && SETTINGS_GETTERS.contains(str)) {
            try {
                return cls.getMethod(str, ContentResolver.class, String.class).invoke(null, this.context.getContentResolver(), str2);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
        if (sResolutionCacheEnabled) {
            zz1 zz1Var = new zz1(cls, ll7.w(str, "/(String)"));
            Object obj2 = MEMBER_CACHE.get(zz1Var);
            if (obj2 == null) {
                try {
                    method2 = cls.getMethod(str, String.class);
                } catch (NoSuchMethodException unused2) {
                    method2 = NEG;
                }
                MEMBER_CACHE.put(zz1Var, method2);
                method = method2;
            } else {
                method = obj2;
            }
        } else {
            try {
                method = cls.getMethod(str, String.class);
            } catch (NoSuchMethodException unused3) {
                method = NEG;
            }
        }
        if (method == NEG) {
            return null;
        }
        try {
            return ((Method) method).invoke(obj, str2);
        } catch (IllegalAccessException | InvocationTargetException unused4) {
            return null;
        }
    }

    public static List<String> splitOnTopLevel(char c, String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        boolean z3 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z2) {
                sb.append(cCharAt);
                z2 = false;
            } else if (z3) {
                if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z3 = false;
                }
                sb.append(cCharAt);
            } else if (cCharAt == '\"') {
                sb.append(cCharAt);
                z3 = true;
            } else if (cCharAt == '(') {
                i++;
                sb.append(cCharAt);
            } else if (cCharAt == ')') {
                if (i > 0) {
                    i--;
                }
                sb.append(cCharAt);
            } else if (cCharAt == c && i == 0) {
                if (z || sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
            } else {
                sb.append(cCharAt);
            }
        }
        if (!z && sb.length() <= 0) {
            return arrayList;
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    public static List<String> tokenize(String str) {
        return splitOnTopLevel('.', str, false);
    }

    private static int topLevelEqualsIdx(String str) {
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (cCharAt == '\\') {
                    z = true;
                } else if (cCharAt == '\"') {
                    z2 = false;
                }
            } else if (cCharAt == '\"') {
                z2 = true;
            } else if (cCharAt == '(') {
                i++;
            } else if (cCharAt != ')') {
                if (cCharAt == '=' && i == 0) {
                    return i2;
                }
            } else if (i > 0) {
                i--;
            }
        }
        return -1;
    }

    private static int topLevelLabelColonIdx(String str) {
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (cCharAt == '\\') {
                    z = true;
                } else if (cCharAt == '\"') {
                    z2 = false;
                }
            } else if (cCharAt == '\"') {
                z2 = true;
            } else if (cCharAt == '(') {
                i++;
            } else if (cCharAt == ')') {
                if (i > 0) {
                    i--;
                }
            } else if (i != 0) {
                continue;
            } else {
                if (cCharAt == ':') {
                    return i2;
                }
                if (cCharAt == '.' || cCharAt == ',') {
                    return -1;
                }
            }
        }
        return -1;
    }

    public static void writeQueryRecord(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr) {
        byteArrayOutputStream.write(bArr != null ? 1 : 0);
        int length = bArr != null ? bArr.length : 0;
        byteArrayOutputStream.write(length & 255);
        byteArrayOutputStream.write((length >>> 8) & 255);
        byteArrayOutputStream.write((length >>> 16) & 255);
        byteArrayOutputStream.write((length >>> 24) & 255);
        if (bArr != null) {
            byteArrayOutputStream.write(bArr, 0, bArr.length);
        }
    }

    public boolean blobDelete(int i, String str) {
        File fileBlobFile = blobFile(i, str);
        if (fileBlobFile == null) {
            return false;
        }
        if (fileBlobFile.delete()) {
            return true;
        }
        return !fileBlobFile.exists();
    }

    public byte[] blobGet(int i, String str) {
        File fileBlobFile = blobFile(i, str);
        if (fileBlobFile != null && fileBlobFile.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(fileBlobFile, "r");
                try {
                    long length = randomAccessFile.length();
                    if (length > 2147483647L) {
                        randomAccessFile.close();
                        return null;
                    }
                    byte[] bArr = new byte[(int) length];
                    randomAccessFile.readFully(bArr);
                    randomAccessFile.close();
                    return bArr;
                } catch (Throwable th) {
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public boolean blobSet(int i, String str, byte[] bArr) {
        File fileBlobFile = blobFile(i, str);
        if (fileBlobFile == null) {
            return false;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        File file = new File(fileBlobFile.getParentFile(), fileBlobFile.getName() + ".tmp");
        synchronized (this.blobLock) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    if (bArr.length > 0) {
                        fileOutputStream.write(bArr);
                    }
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    if (atomicReplace(file, fileBlobFile)) {
                        return true;
                    }
                    file.delete();
                    return false;
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                file.delete();
                return false;
            }
        }
    }

    public Object evaluateJvmExpression(String str) {
        if (str == null || str.isEmpty() || str.length() > MAX_EXPR_BYTES) {
            return null;
        }
        try {
            List<String> listSplitOnTopLevel = splitOnTopLevel(';', str, true);
            if (!listSplitOnTopLevel.isEmpty() && listSplitOnTopLevel.size() <= 17) {
                HashMap map = new HashMap();
                Iterator<String> it = listSplitOnTopLevel.iterator();
                Object objEvaluateExpr = null;
                while (it.hasNext()) {
                    String strTrim = it.next().trim();
                    if (!strTrim.isEmpty()) {
                        if (strTrim.startsWith("let ") || strTrim.startsWith("let\t")) {
                            int i = topLevelEqualsIdx(strTrim);
                            if (i < 0) {
                                return null;
                            }
                            String strTrim2 = strTrim.substring(3, i).trim();
                            if (!isValidIdent(strTrim2)) {
                                return null;
                            }
                            map.put(strTrim2, evaluateExpr(strTrim.substring(i + 1).trim(), map));
                        } else {
                            objEvaluateExpr = evaluateExpr(strTrim, map);
                        }
                    }
                }
                return objEvaluateExpr;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public String generateUuid() {
        return UUID.randomUUID().toString();
    }

    public int httpDownloadToBlob(String str, String str2, int i, String str3) throws Throwable {
        File fileBlobFile = blobFile(i, str3);
        if (fileBlobFile == null) {
            return -1;
        }
        File file = new File(fileBlobFile.getParentFile(), fileBlobFile.getName() + ".tmp");
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection2.setRequestMethod("GET");
                    httpURLConnection2.setConnectTimeout(30000);
                    httpURLConnection2.setReadTimeout(30000);
                    if (str2 != null) {
                        for (String str4 : str2.split("\r\n")) {
                            int iIndexOf = str4.indexOf(58);
                            if (iIndexOf > 0) {
                                httpURLConnection2.setRequestProperty(str4.substring(0, iIndexOf).trim(), str4.substring(iIndexOf + 1).trim());
                            }
                        }
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    if (responseCode >= 200 && responseCode < 300) {
                        InputStream inputStream = httpURLConnection2.getInputStream();
                        if (inputStream != null) {
                            synchronized (this.blobLock) {
                                try {
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            byte[] bArr = new byte[8192];
                                            while (true) {
                                                int i2 = inputStream.read(bArr);
                                                if (i2 == -1) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i2);
                                                throw th;
                                            }
                                            fileOutputStream.getFD().sync();
                                            fileOutputStream.close();
                                            inputStream.close();
                                            if (!atomicReplace(file, fileBlobFile)) {
                                                file.delete();
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    inputStream.close();
                                    throw th4;
                                }
                            }
                        }
                        httpURLConnection2.disconnect();
                        return -1;
                    }
                    InputStream errorStream = httpURLConnection2.getErrorStream();
                    if (errorStream != null) {
                        try {
                            do {
                            } while (errorStream.read(new byte[MAX_EXPR_BYTES]) != -1);
                            errorStream.close();
                        } catch (Throwable th5) {
                            errorStream.close();
                            throw th5;
                        }
                    }
                    httpURLConnection2.disconnect();
                    return responseCode;
                } catch (IOException unused) {
                    httpURLConnection = httpURLConnection2;
                    file.delete();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return -1;
                } catch (Throwable th6) {
                    th = th6;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException unused2) {
        }
    }

    public HttpResult httpGet(String str, String str2) {
        return httpExecute("GET", str, str2, null);
    }

    public HttpResult httpPost(String str, String str2, byte[] bArr) {
        return httpExecute("POST", str, str2, bArr);
    }

    public String kvGet(String str) {
        return this.prefs.getString(str, null);
    }

    public boolean kvSet(String str, String str2) {
        this.prefs.edit().putString(str, str2).apply();
        return true;
    }

    public byte[] platformQueryBytes(int i) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        int i2 = 0;
        try {
            if (i == 107) {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (i2 <= 6) {
                    try {
                        if (networkCapabilities.hasTransport(i2)) {
                            arrayList.add(Integer.valueOf(i2));
                        }
                    } catch (Exception unused) {
                    }
                    i2++;
                }
                return encodeRepeatedInt32(63, arrayList);
            }
            if (i != 111) {
                if (i != 112) {
                    return null;
                }
                LocaleList locales = this.context.getResources().getConfiguration().getLocales();
                ArrayList arrayList2 = new ArrayList(locales.size());
                while (i2 < locales.size()) {
                    arrayList2.add(locales.get(i2).toString());
                    i2++;
                }
                return encodeRepeatedString(87, arrayList2);
            }
            InputMethodManager inputMethodManager = (InputMethodManager) this.context.getSystemService("input_method");
            if (inputMethodManager == null) {
                return null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<InputMethodInfo> it = inputMethodManager.getInputMethodList().iterator();
            while (it.hasNext()) {
                Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                while (it2.hasNext()) {
                    String locale = it2.next().getLocale();
                    if (!locale.isEmpty()) {
                        linkedHashSet.add(locale);
                    }
                }
            }
            return encodeRepeatedString(86, new ArrayList(linkedHashSet));
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Long platformQueryInt(int i) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            try {
                switch (i) {
                    case 100:
                        ApplicationInfo applicationInfo = this.applicationInfo;
                        if (applicationInfo != null) {
                            return Long.valueOf((applicationInfo.flags & 2) != 0 ? 1L : 0L);
                        }
                        return null;
                    case 101:
                        Class.forName("com.unity3d.player.UnityPlayer");
                        return 1L;
                    case 102:
                    case 112:
                    case 113:
                    case 115:
                    case 120:
                    case 140:
                    case 141:
                    case 142:
                    case 149:
                    default:
                        return null;
                    case 103:
                        PackageInfo packageInfo = this.packageInfo;
                        if (packageInfo != null) {
                            return Build.VERSION.SDK_INT >= 28 ? Long.valueOf(packageInfo.getLongVersionCode()) : Long.valueOf(packageInfo.versionCode);
                        }
                        return null;
                    case 104:
                        return Long.valueOf(Build.VERSION.SDK_INT);
                    case 105:
                        return Long.valueOf(Runtime.getRuntime().availableProcessors());
                    case 106:
                        TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService("phone");
                        return Long.valueOf(telephonyManager != null ? telephonyManager.getPhoneType() : 0L);
                    case 107:
                        String str = System.getenv("PATH");
                        if (str != null) {
                            for (String str2 : str.split(":")) {
                                if (new File(str2, "su").exists()) {
                                    return 1L;
                                }
                            }
                        }
                        return 0L;
                    case 108:
                        return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "adb_enabled", 0));
                    case 109:
                        Intent intent = this.batteryIntent;
                        if (intent != null) {
                            return Long.valueOf(intent.getIntExtra("plugged", -1) == 2 ? 1L : 0L);
                        }
                        return 0L;
                    case 110:
                        return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "stay_on_while_plugged_in", 0) != 0 ? 1L : 0L);
                    case 111:
                        String externalStorageState = Environment.getExternalStorageState();
                        return Long.valueOf(("mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) ? 1L : 0L);
                    case 114:
                        return 0L;
                    case 116:
                        return Long.valueOf(this.context.getResources().getDisplayMetrics().densityDpi);
                    case 117:
                        return Long.valueOf(this.context.getResources().getDisplayMetrics().widthPixels);
                    case 118:
                        return Long.valueOf(this.context.getResources().getDisplayMetrics().heightPixels);
                    case 119:
                        return Long.valueOf(this.context.getResources().getConfiguration().uiMode);
                    case 121:
                        ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                        if (connectivityManager != null) {
                            return Long.valueOf(connectivityManager.getActiveNetwork() != null ? 1L : 0L);
                        }
                        return 0L;
                    case 122:
                        ConnectivityManager connectivityManager2 = (ConnectivityManager) this.context.getSystemService("connectivity");
                        if (connectivityManager2 != null && (activeNetwork = connectivityManager2.getActiveNetwork()) != null && (networkCapabilities = connectivityManager2.getNetworkCapabilities(activeNetwork)) != null) {
                            if (!networkCapabilities.hasTransport(1)) {
                                networkCapabilities.hasTransport(0);
                                return 0L;
                            }
                            return 1L;
                        }
                        return 0L;
                    case 123:
                        ConnectivityManager connectivityManager3 = (ConnectivityManager) this.context.getSystemService("connectivity");
                        if (connectivityManager3 != null) {
                            return Long.valueOf(connectivityManager3.isActiveNetworkMetered() ? 1L : 0L);
                        }
                        return 0L;
                    case 124:
                        return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "airplane_mode_on", 0));
                    case 125:
                        return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes());
                    case 126:
                        return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes());
                    case 127:
                        ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
                        if (activityManager != null) {
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            activityManager.getMemoryInfo(memoryInfo);
                            return Long.valueOf(memoryInfo.totalMem);
                        }
                        return null;
                    case 128:
                        ActivityManager activityManager2 = (ActivityManager) this.context.getSystemService("activity");
                        if (activityManager2 != null) {
                            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                            activityManager2.getMemoryInfo(memoryInfo2);
                            return Long.valueOf(memoryInfo2.availMem);
                        }
                        return null;
                    case 129:
                        return Long.valueOf(Runtime.getRuntime().freeMemory());
                    case 130:
                        return Long.valueOf(Runtime.getRuntime().totalMemory());
                    case 131:
                        return Long.valueOf(SystemClock.uptimeMillis());
                    case 132:
                        return Long.valueOf(SystemClock.elapsedRealtime());
                    case 133:
                        AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
                        if (audioManager != null) {
                            int streamVolume = audioManager.getStreamVolume(3);
                            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                            return Long.valueOf(streamMaxVolume > 0 ? (((long) streamVolume) * 100) / ((long) streamMaxVolume) : 0L);
                        }
                        return null;
                    case 134:
                        Intent intent2 = this.batteryIntent;
                        if (intent2 != null) {
                            return Long.valueOf(intent2.getIntExtra("status", -1));
                        }
                        return null;
                    case 135:
                        PowerManager powerManager = (PowerManager) this.context.getSystemService("power");
                        return Long.valueOf((powerManager == null || !powerManager.isPowerSaveMode()) ? 0L : 1L);
                    case 136:
                        Intent intent3 = this.batteryIntent;
                        if (intent3 != null) {
                            return Long.valueOf(intent3.getIntExtra("plugged", -1));
                        }
                        return null;
                    case 137:
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        return Long.valueOf(runningAppProcessInfo.importance <= 100 ? 1L : 0L);
                    case 138:
                        AudioManager audioManager2 = (AudioManager) this.context.getSystemService("audio");
                        return Long.valueOf((audioManager2 == null || !audioManager2.isWiredHeadsetOn()) ? 0L : 1L);
                    case 139:
                        return Long.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000);
                    case 143:
                        return Long.valueOf(Settings.Secure.getInt(this.context.getContentResolver(), "accessibility_display_inversion_enabled", 0));
                    case 144:
                        return Long.valueOf((long) (this.context.getResources().getConfiguration().fontScale * 1000.0f));
                    case 145:
                        try {
                            return Long.valueOf((long) (Settings.Global.getFloat(this.context.getContentResolver(), "animator_duration_scale", 1.0f) * 1000.0f));
                        } catch (Exception unused) {
                            return 1000L;
                        }
                    case 146:
                        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
                        float f = displayMetrics.xdpi;
                        if (f > 0.0f) {
                            float f2 = displayMetrics.ydpi;
                            if (f2 > 0.0f) {
                                double d = displayMetrics.widthPixels / f;
                                double d2 = displayMetrics.heightPixels / f2;
                                return Long.valueOf((long) (Math.sqrt((d2 * d2) + (d * d)) * 1000.0d));
                            }
                        }
                        return null;
                    case 147:
                        int i2 = Settings.System.getInt(this.context.getContentResolver(), "screen_brightness", -1);
                        if (i2 >= 0) {
                            return Long.valueOf((((long) i2) * 1000) / 255);
                        }
                        return null;
                    case 148:
                        Intent intent4 = this.batteryIntent;
                        if (intent4 != null) {
                            int intExtra = intent4.getIntExtra("level", -1);
                            int intExtra2 = intent4.getIntExtra("scale", -1);
                            if (intExtra >= 0 && intExtra2 > 0) {
                                return Long.valueOf((((long) intExtra) * 1000) / ((long) intExtra2));
                            }
                        }
                        return null;
                    case 150:
                        if (Build.VERSION.SDK_INT >= 30) {
                            return Long.valueOf(((Number) Class.forName("android.os.ext.SdkExtensions").getMethod("getExtensionVersion", Integer.TYPE).invoke(null, 30)).longValue());
                        }
                        return 0L;
                    case 151:
                        return Long.valueOf(Runtime.getRuntime().maxMemory());
                    case 152:
                        return Long.valueOf(Settings.Secure.getInt(this.context.getContentResolver(), "accessibility_display_daltonizer_enabled", 0) != 0 ? 1L : 0L);
                }
            } catch (SecurityException | Exception unused2) {
            }
        } catch (ClassNotFoundException | Exception unused3) {
        }
    }

    public byte[] platformQueryIntBatch(int[] iArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(iArr.length * 9).order(ByteOrder.LITTLE_ENDIAN);
        for (int i : iArr) {
            Long lPlatformQueryInt = platformQueryInt(i);
            byteBufferOrder.put((byte) (lPlatformQueryInt != null ? 1 : 0));
            byteBufferOrder.putLong(lPlatformQueryInt != null ? lPlatformQueryInt.longValue() : 0L);
        }
        return byteBufferOrder.array();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:98:0x010a A[RETURN] */
    public String platformQueryString(int i) {
        int iIndexOf;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        String networkOperator;
        String networkOperatorName;
        try {
            switch (i) {
                case 100:
                    return this.installerPackage;
                case 101:
                case 105:
                case 106:
                case 107:
                case 111:
                case 112:
                case 114:
                case 115:
                case 116:
                default:
                    return null;
                case 102:
                    if (Build.VERSION.SDK_INT >= 31) {
                        return Build.SOC_MODEL;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                return null;
                            }
                            if (line.startsWith("Hardware") && (iIndexOf = line.indexOf(58)) >= 0) {
                                String strTrim = line.substring(iIndexOf + 1).trim();
                                bufferedReader.close();
                                return strTrim;
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        return null;
                    }
                case 103:
                    if (sGpuModel == null) {
                        synchronized (Coherence.class) {
                            try {
                                if (sGpuModel == null) {
                                    sGpuModel = queryGlRenderer();
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                            break;
                        }
                    }
                    if (!sGpuModel.isEmpty()) {
                        return sGpuModel;
                    }
                    return null;
                case 104:
                    ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                    if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                        return "none";
                    }
                    if (networkCapabilities.hasTransport(1)) {
                        return "wifi";
                    }
                    if (networkCapabilities.hasTransport(0)) {
                        return "cellular";
                    }
                    return networkCapabilities.hasTransport(3) ? "ethernet" : "other";
                case 108:
                    TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService("phone");
                    if (telephonyManager == null || (networkOperator = telephonyManager.getNetworkOperator()) == null || networkOperator.isEmpty()) {
                        return null;
                    }
                    return networkOperator;
                case 109:
                    TelephonyManager telephonyManager2 = (TelephonyManager) this.context.getSystemService("phone");
                    if (telephonyManager2 == null || (networkOperatorName = telephonyManager2.getNetworkOperatorName()) == null || networkOperatorName.isEmpty()) {
                        return null;
                    }
                    return networkOperatorName;
                case 110:
                    return Locale.getDefault().toLanguageTag();
                case 113:
                    return TimeZone.getDefault().getID();
                case 117:
                    return this.context.getPackageName();
                case 118:
                    PackageInfo packageInfo = this.packageInfo;
                    if (packageInfo != null) {
                        return packageInfo.versionName;
                    }
                    return null;
                case 119:
                    return Build.VERSION.RELEASE;
            }
        } catch (SecurityException | Exception unused) {
        }
    }

    public byte[] platformQueryStringBatch(int[] iArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i : iArr) {
            String strPlatformQueryString = platformQueryString(i);
            writeQueryRecord(byteArrayOutputStream, strPlatformQueryString != null ? strPlatformQueryString.getBytes(StandardCharsets.UTF_8) : platformQueryBytes(i));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public Boolean reflectBool(String str) {
        Object objResolvePath = resolvePath(str);
        if (objResolvePath instanceof Boolean) {
            return (Boolean) objResolvePath;
        }
        return null;
    }

    public Double reflectDouble(String str) {
        Object objResolvePath = resolvePath(str);
        if (objResolvePath instanceof Number) {
            return Double.valueOf(((Number) objResolvePath).doubleValue());
        }
        return null;
    }

    public Boolean reflectEvalBool(String str) {
        Object objEvaluateJvmExpression = evaluateJvmExpression(str);
        if (objEvaluateJvmExpression instanceof Boolean) {
            return (Boolean) objEvaluateJvmExpression;
        }
        return null;
    }

    public Long reflectEvalInt(String str) {
        Object objEvaluateJvmExpression = evaluateJvmExpression(str);
        if (objEvaluateJvmExpression instanceof Number) {
            return Long.valueOf(((Number) objEvaluateJvmExpression).longValue());
        }
        return null;
    }

    public String reflectEvalString(String str) {
        Object objEvaluateJvmExpression = evaluateJvmExpression(str);
        if (objEvaluateJvmExpression instanceof String) {
            return (String) objEvaluateJvmExpression;
        }
        return null;
    }

    public Long reflectInt(String str) {
        Object objResolvePath = resolvePath(str);
        if (objResolvePath instanceof Number) {
            return Long.valueOf(((Number) objResolvePath).longValue());
        }
        return null;
    }

    public String reflectListJvm(String str) {
        boolean z;
        boolean z2;
        Object objEvaluateJvmExpression = evaluateJvmExpression(str);
        if (objEvaluateJvmExpression == null) {
            return null;
        }
        Class<?> cls = objEvaluateJvmExpression instanceof Class ? (Class) objEvaluateJvmExpression : objEvaluateJvmExpression.getClass();
        if (g.a(cls, null)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Field[] fields = cls.getFields();
        int length = fields.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= length) {
                z2 = false;
                break;
            }
            String str2 = "F\t" + fields[i2].getName() + "\n";
            if (str2.length() + sb.length() > MAX_LISTING_BYTES) {
                z2 = true;
                break;
            }
            sb.append(str2);
            i2++;
        }
        if (!z2) {
            Method[] methods = cls.getMethods();
            int length2 = methods.length;
            while (true) {
                if (i >= length2) {
                    z = z2;
                    break;
                }
                String strO = rz1.o(new StringBuilder("M\t"), methodDescriptor(methods[i]), "\n");
                if (strO.length() + sb.length() > MAX_LISTING_BYTES) {
                    break;
                }
                sb.append(strO);
                i++;
            }
        } else {
            z = z2;
            break;
        }
        if (z) {
            sb.append("...\n");
        }
        return sb.toString();
    }

    public String reflectString(String str) {
        Object objResolvePath = resolvePath(str);
        if (objResolvePath instanceof String) {
            return (String) objResolvePath;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r1 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        if (r2 == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolvePath(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L94
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto L94
            java.util.List r9 = tokenize(r9)
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto L94
            int r1 = r9.size()
            r2 = 32
            if (r1 > r2) goto L94
            r1 = 0
            java.lang.Object r2 = r9.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "context"
            boolean r3 = r3.equals(r2)
            r4 = 1
            if (r3 == 0) goto L2e
            android.content.Context r1 = r8.context
            goto L7d
        L2e:
            java.lang.String r3 = "stickyIntent("
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L4b
            java.lang.String r1 = extractStringArg(r2)
            if (r1 != 0) goto L3d
            return r0
        L3d:
            android.content.Context r2 = r8.context     // Catch: java.lang.Throwable -> L4a
            android.content.IntentFilter r3 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L4a
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L4a
            android.content.Intent r1 = r2.registerReceiver(r0, r3)     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto L7d
        L4a:
            return r0
        L4b:
            int r2 = r9.size()
            r3 = r0
        L50:
            r5 = -1
            if (r2 < r4) goto L73
            int r6 = r2 + (-1)
            java.lang.Object r6 = r9.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            r7 = 40
            int r6 = r6.indexOf(r7)
            if (r6 != r5) goto L70
            java.lang.String r3 = join(r9, r1, r2)
            java.lang.Class r3 = cachedForName(r3)
            if (r3 == 0) goto L70
            r4 = r2
        L6e:
            r1 = r3
            goto L75
        L70:
            int r2 = r2 + (-1)
            goto L50
        L73:
            r4 = r5
            goto L6e
        L75:
            if (r1 == 0) goto L94
            boolean r2 = com.unity3d.coherence.g.a(r1, r0)
            if (r2 != 0) goto L94
        L7d:
            int r2 = r9.size()
            if (r4 >= r2) goto L93
            if (r1 != 0) goto L86
            return r0
        L86:
            java.lang.Object r2 = r9.get(r4)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r8.dispatchSegment(r1, r2)
            int r4 = r4 + 1
            goto L7d
        L93:
            return r1
        L94:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.Coherence.resolvePath(java.lang.String):java.lang.Object");
    }
}
