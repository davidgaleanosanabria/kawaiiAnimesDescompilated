package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gta {
    public final Context a;
    public final cv6 b;
    public final pq7 c;
    public final ScheduledThreadPoolExecutor e;
    public final eta g;
    public final ij0 d = new ij0(0);
    public boolean f = false;

    public gta(cv6 cv6Var, eta etaVar, pq7 pq7Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = cv6Var;
        this.g = etaVar;
        this.c = pq7Var;
        this.a = context;
        this.e = scheduledThreadPoolExecutor;
    }

    public final void a(dta dtaVar, IOException iOException) {
        synchronized (this.d) {
            String str = dtaVar.c;
            if (this.d.containsKey(str)) {
                ArrayDeque arrayDeque = (ArrayDeque) this.d.get(str);
                tda tdaVar = (tda) arrayDeque.poll();
                if (tdaVar != null) {
                    if (iOException == null) {
                        tdaVar.a(null);
                    } else {
                        tdaVar.a.q(iOException);
                    }
                }
                if (arrayDeque.isEmpty()) {
                    this.d.remove(str);
                }
            }
        }
    }

    public final boolean b(dta dtaVar) throws IOException {
        pq7 pq7Var = this.c;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) pq7Var.G;
        b24 b24Var = (b24) pq7Var.E;
        try {
            String str = dtaVar.b;
            String str2 = dtaVar.a;
            int iHashCode = str.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && str.equals("U")) {
                    FirebaseInstallations firebaseInstallations = (FirebaseInstallations) b24Var;
                    String str3 = ((qv0) pq7.P(firebaseInstallations.d())).a;
                    firebaseMessaging.a();
                    pq7Var.S(str2, str3, (String) pq7.P(firebaseInstallations.c()), "unsubscribe");
                    Log.isLoggable("FirebaseMessaging", 3);
                    return true;
                }
            } else if (str.equals("S")) {
                FirebaseInstallations firebaseInstallations2 = (FirebaseInstallations) b24Var;
                String str4 = ((qv0) pq7.P(firebaseInstallations2.d())).a;
                firebaseMessaging.a();
                pq7Var.S(str2, str4, (String) pq7.P(firebaseInstallations2.c()), "subscribe");
                Log.isLoggable("FirebaseMessaging", 3);
                return true;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        } catch (IOException e) {
            if ("SERVICE_NOT_AVAILABLE".equals(e.getMessage()) || "INTERNAL_SERVER_ERROR".equals(e.getMessage()) || "TOO_MANY_REQUESTS".equals(e.getMessage())) {
                e.getMessage();
                return false;
            }
            if (e.getMessage() == null) {
                return false;
            }
            throw e;
        }
    }

    public final qxc c(dta dtaVar) {
        ArrayDeque arrayDeque;
        eta etaVar = this.g;
        synchronized (etaVar) {
            b68 b68Var = etaVar.a;
            String str = dtaVar.c;
            b68Var.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains(",")) {
                synchronized (((ArrayDeque) b68Var.E)) {
                    if (((ArrayDeque) b68Var.E).add(str)) {
                        ((ScheduledThreadPoolExecutor) b68Var.F).execute(new zp6(b68Var, (byte) 8));
                    }
                }
            }
        }
        tda tdaVar = new tda();
        synchronized (this.d) {
            String str2 = dtaVar.c;
            if (this.d.containsKey(str2)) {
                arrayDeque = (ArrayDeque) this.d.get(str2);
            } else {
                ArrayDeque arrayDeque2 = new ArrayDeque();
                this.d.put(str2, arrayDeque2);
                arrayDeque = arrayDeque2;
            }
            arrayDeque.add(tdaVar);
        }
        return tdaVar.a;
    }

    public final synchronized void d(boolean z) {
        this.f = z;
    }

    public final void e() {
        boolean z;
        if (this.g.a() != null) {
            synchronized (this) {
                z = this.f;
            }
            if (z) {
                return;
            }
            g(0L);
        }
    }

    public final boolean f() {
        while (true) {
            synchronized (this) {
                dta dtaVarA = this.g.a();
                if (dtaVarA == null) {
                    Log.isLoggable("FirebaseMessaging", 3);
                    return true;
                }
                try {
                    if (!b(dtaVarA)) {
                        return false;
                    }
                    this.g.b(dtaVarA);
                    a(dtaVarA, null);
                } catch (IOException e) {
                    e.getMessage();
                    this.g.b(dtaVarA);
                    a(dtaVarA, e);
                }
            }
        }
    }

    public final void g(long j) {
        this.e.schedule(new ita(this, this.a, this.b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        d(true);
    }
}
