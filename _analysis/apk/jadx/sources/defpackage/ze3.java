package defpackage;

import android.view.ViewTreeObserver;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class ze3 implements vd4 {
    public final /* synthetic */ byte D;
    public final Object E;
    public final Object F;
    public final Object G;

    public /* synthetic */ ze3(Object obj, Object obj2, Object obj3, byte b) {
        this.D = b;
        this.E = obj;
        this.F = obj2;
        this.G = obj3;
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "map";
        } else if (i == 2) {
            objArr[0] = "compute";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 3) {
            objArr[1] = "recursionDetected";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i != 3 && i != 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final AssertionError b(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + te6.E + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + ((ue6) this.E));
        ue6.e(assertionError);
        return assertionError;
    }

    public final AssertionError c(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + ((ue6) this.E));
        ue6.e(assertionError);
        return assertionError;
    }

    public final AssertionError d(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + ((ue6) this.E), th);
        ue6.e(assertionError);
        return assertionError;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[Catch: all -> 0x00fa, TryCatch #2 {all -> 0x00fa, blocks: (B:22:0x0067, B:25:0x0072, B:27:0x0078, B:29:0x007c, B:31:0x0081, B:32:0x0084, B:34:0x0087, B:36:0x008d, B:38:0x0091, B:39:0x0094, B:40:0x0097, B:42:0x009a, B:55:0x00bd, B:59:0x00c9, B:60:0x00cd, B:61:0x00ce, B:62:0x00d0, B:67:0x00d9, B:69:0x00e4, B:70:0x00e8, B:71:0x00e9, B:72:0x00ec, B:74:0x00f0, B:75:0x00f3, B:77:0x00f5, B:78:0x00f9, B:64:0x00d2, B:65:0x00d6, B:57:0x00c3, B:73:0x00ed, B:45:0x00a1, B:48:0x00ad, B:52:0x00b7, B:53:0x00bb), top: B:93:0x0067, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[Catch: all -> 0x00fa, TryCatch #2 {all -> 0x00fa, blocks: (B:22:0x0067, B:25:0x0072, B:27:0x0078, B:29:0x007c, B:31:0x0081, B:32:0x0084, B:34:0x0087, B:36:0x008d, B:38:0x0091, B:39:0x0094, B:40:0x0097, B:42:0x009a, B:55:0x00bd, B:59:0x00c9, B:60:0x00cd, B:61:0x00ce, B:62:0x00d0, B:67:0x00d9, B:69:0x00e4, B:70:0x00e8, B:71:0x00e9, B:72:0x00ec, B:74:0x00f0, B:75:0x00f3, B:77:0x00f5, B:78:0x00f9, B:64:0x00d2, B:65:0x00d6, B:57:0x00c3, B:73:0x00ed, B:45:0x00a1, B:48:0x00ad, B:52:0x00b7, B:53:0x00bb), top: B:93:0x0067, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[Catch: all -> 0x00fa, TryCatch #2 {all -> 0x00fa, blocks: (B:22:0x0067, B:25:0x0072, B:27:0x0078, B:29:0x007c, B:31:0x0081, B:32:0x0084, B:34:0x0087, B:36:0x008d, B:38:0x0091, B:39:0x0094, B:40:0x0097, B:42:0x009a, B:55:0x00bd, B:59:0x00c9, B:60:0x00cd, B:61:0x00ce, B:62:0x00d0, B:67:0x00d9, B:69:0x00e4, B:70:0x00e8, B:71:0x00e9, B:72:0x00ec, B:74:0x00f0, B:75:0x00f3, B:77:0x00f5, B:78:0x00f9, B:64:0x00d2, B:65:0x00d6, B:57:0x00c3, B:73:0x00ed, B:45:0x00a1, B:48:0x00ad, B:52:0x00b7, B:53:0x00bb), top: B:93:0x0067, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0094 A[Catch: all -> 0x00fa, TryCatch #2 {all -> 0x00fa, blocks: (B:22:0x0067, B:25:0x0072, B:27:0x0078, B:29:0x007c, B:31:0x0081, B:32:0x0084, B:34:0x0087, B:36:0x008d, B:38:0x0091, B:39:0x0094, B:40:0x0097, B:42:0x009a, B:55:0x00bd, B:59:0x00c9, B:60:0x00cd, B:61:0x00ce, B:62:0x00d0, B:67:0x00d9, B:69:0x00e4, B:70:0x00e8, B:71:0x00e9, B:72:0x00ec, B:74:0x00f0, B:75:0x00f3, B:77:0x00f5, B:78:0x00f9, B:64:0x00d2, B:65:0x00d6, B:57:0x00c3, B:73:0x00ed, B:45:0x00a1, B:48:0x00ad, B:52:0x00b7, B:53:0x00bb), top: B:93:0x0067, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x009a A[Catch: all -> 0x00fa, TRY_LEAVE, TryCatch #2 {all -> 0x00fa, blocks: (B:22:0x0067, B:25:0x0072, B:27:0x0078, B:29:0x007c, B:31:0x0081, B:32:0x0084, B:34:0x0087, B:36:0x008d, B:38:0x0091, B:39:0x0094, B:40:0x0097, B:42:0x009a, B:55:0x00bd, B:59:0x00c9, B:60:0x00cd, B:61:0x00ce, B:62:0x00d0, B:67:0x00d9, B:69:0x00e4, B:70:0x00e8, B:71:0x00e9, B:72:0x00ec, B:74:0x00f0, B:75:0x00f3, B:77:0x00f5, B:78:0x00f9, B:64:0x00d2, B:65:0x00d6, B:57:0x00c3, B:73:0x00ed, B:45:0x00a1, B:48:0x00ad, B:52:0x00b7, B:53:0x00bb), top: B:93:0x0067, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x009f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7 A[Catch: all -> 0x00bc, TRY_ENTER, TryCatch #3 {all -> 0x00bc, blocks: (B:45:0x00a1, B:48:0x00ad, B:52:0x00b7, B:53:0x00bb), top: B:94:0x00a1, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.vd4
    public Object invoke(Object obj) {
        Object objPut;
        st3 st3VarD;
        byte b = this.D;
        oab oabVar = oab.a;
        Object obj2 = this.G;
        Object obj3 = this.F;
        Object obj4 = this.E;
        switch (b) {
            case 0:
                vwa vwaVar = (vwa) obj;
                af3 af3Var = (af3) vwaVar;
                if (!((cp) ((fl) sm2.Q((af3) obj3)).m97getDragAndDropManager()).b.contains(af3Var) || !i6c.B(af3Var, sbc.t((se3) obj2))) {
                    return uwa.D;
                }
                ((yo8) obj4).D = vwaVar;
                return uwa.F;
            case 1:
                Object obj5 = s27.g;
                ue6 ue6Var = (ue6) obj4;
                yf7 yf7Var = ue6Var.b;
                fq9 fq9Var = ue6Var.a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj3;
                Object obj6 = concurrentHashMap.get(obj);
                AssertionError assertionErrorC = null;
                te6 te6Var = te6.E;
                if (obj6 != null && obj6 != te6Var) {
                    s27.N(obj6);
                    if (obj6 == obj5) {
                        return null;
                    }
                    return obj6;
                }
                fq9Var.lock();
                try {
                    Object objInvoke = concurrentHashMap.get(obj);
                    te6 te6Var2 = te6.F;
                    if (objInvoke == te6Var) {
                        st3 st3VarD2 = ue6Var.d(obj, "");
                        if (st3VarD2 == null) {
                            a(3);
                            throw null;
                        }
                        if (st3VarD2.c) {
                            objInvoke = te6Var2;
                            if (objInvoke != te6Var2) {
                                st3VarD = ue6Var.d(obj, "");
                                if (st3VarD != null) {
                                    a(3);
                                    throw null;
                                }
                                if (!st3VarD.c) {
                                    objInvoke = st3VarD.b;
                                } else if (objInvoke != null) {
                                    s27.N(objInvoke);
                                    if (objInvoke == obj5) {
                                        objInvoke = null;
                                    }
                                } else {
                                    concurrentHashMap.put(obj, te6Var);
                                    objInvoke = ((vd4) obj2).invoke(obj);
                                    if (objInvoke != null) {
                                        obj5 = objInvoke;
                                    }
                                    objPut = concurrentHashMap.put(obj, obj5);
                                    if (objPut != te6Var) {
                                        assertionErrorC = c(obj, objPut);
                                        throw assertionErrorC;
                                    }
                                }
                            } else if (objInvoke != null) {
                                s27.N(objInvoke);
                                if (objInvoke == obj5) {
                                    objInvoke = null;
                                }
                            } else {
                                concurrentHashMap.put(obj, te6Var);
                                objInvoke = ((vd4) obj2).invoke(obj);
                                if (objInvoke != null) {
                                    obj5 = objInvoke;
                                }
                                objPut = concurrentHashMap.put(obj, obj5);
                                if (objPut != te6Var) {
                                    assertionErrorC = c(obj, objPut);
                                    throw assertionErrorC;
                                }
                            }
                        } else {
                            objInvoke = st3VarD2.b;
                        }
                    } else if (objInvoke != te6Var2) {
                        st3VarD = ue6Var.d(obj, "");
                        if (st3VarD != null) {
                            a(3);
                            throw null;
                        }
                        if (!st3VarD.c) {
                            objInvoke = st3VarD.b;
                        } else if (objInvoke != null) {
                            s27.N(objInvoke);
                            if (objInvoke == obj5) {
                                objInvoke = null;
                            }
                        } else {
                            concurrentHashMap.put(obj, te6Var);
                            objInvoke = ((vd4) obj2).invoke(obj);
                            if (objInvoke != null) {
                                obj5 = objInvoke;
                            }
                            objPut = concurrentHashMap.put(obj, obj5);
                            if (objPut != te6Var) {
                                assertionErrorC = c(obj, objPut);
                                throw assertionErrorC;
                            }
                        }
                    } else if (objInvoke != null) {
                        s27.N(objInvoke);
                        if (objInvoke == obj5) {
                            objInvoke = null;
                        }
                    } else {
                        try {
                            concurrentHashMap.put(obj, te6Var);
                            objInvoke = ((vd4) obj2).invoke(obj);
                            if (objInvoke != null) {
                                obj5 = objInvoke;
                            }
                            objPut = concurrentHashMap.put(obj, obj5);
                            if (objPut != te6Var) {
                                assertionErrorC = c(obj, objPut);
                                throw assertionErrorC;
                            }
                        } catch (Throwable th) {
                            if (od7.v(th)) {
                                try {
                                    Object objRemove = concurrentHashMap.remove(obj);
                                    if (objRemove != te6Var) {
                                        throw b(obj, objRemove);
                                    }
                                    throw th;
                                } catch (Throwable th2) {
                                    throw d(obj, th2);
                                }
                            }
                            if (th != assertionErrorC) {
                                Object objPut2 = concurrentHashMap.put(obj, new fxb(th));
                                if (objPut2 != te6Var) {
                                    throw c(obj, objPut2);
                                }
                                yf7Var.getClass();
                                throw th;
                            }
                            try {
                                concurrentHashMap.remove(obj);
                                yf7Var.getClass();
                                throw th;
                            } catch (Throwable th3) {
                                throw d(obj, th3);
                            }
                            fq9Var.unlock();
                            throw th;
                        }
                    }
                    fq9Var.unlock();
                    return objInvoke;
                } catch (Throwable th4) {
                    fq9Var.unlock();
                    throw th4;
                }
            case 2:
                ((n60) obj).getClass();
                n60 n60Var = (n60) obj4;
                int i = n60Var.a;
                Integer num = (Integer) obj3;
                if (num == null || i != num.intValue()) {
                    ((vd4) obj2).invoke(Integer.valueOf(n60Var.a));
                }
                return oabVar;
            default:
                qn8 qn8Var = (qn8) obj4;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj3;
                qnb qnbVar = (qnb) obj2;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(qnbVar);
                } else {
                    qn8Var.D.getViewTreeObserver().removeOnPreDrawListener(qnbVar);
                }
                return oabVar;
        }
    }
}
