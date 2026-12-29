package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.darkdeveloper.kawaiianimes.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ud7 {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public IconCompat h;
    public int i;
    public int j;
    public y5c l;
    public byte m;
    public int n;
    public boolean o;
    public String q;
    public Bundle r;
    public String u;
    public final boolean v;
    public final Notification w;
    public final ArrayList x;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean k = true;
    public boolean p = false;
    public int s = 0;
    public int t = 0;

    public ud7(Context context, String str) {
        Notification notification = new Notification();
        this.w = notification;
        this.a = context;
        this.u = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.j = 0;
        this.x = new ArrayList();
        this.v = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i, PendingIntent pendingIntent, String str) {
        this.b.add(new pd7(i == 0 ? null : IconCompat.b(i), str, pendingIntent, new Bundle(), null, true, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.graphics.drawable.Icon] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final Notification b() {
        Notification.Builder builder;
        String strU0;
        Bundle[] bundleArr;
        int i;
        ArrayList arrayList;
        ?? r16;
        int i2;
        kh9 kh9Var = new kh9();
        kh9Var.G = new Bundle();
        kh9Var.F = this;
        Context context = this.a;
        kh9Var.D = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = ua0.b(context, this.u);
            kh9Var.E = builder;
        } else {
            builder = new Notification.Builder(context);
            kh9Var.E = builder;
        }
        Notification notification = this.w;
        ?? r8 = 0;
        int i3 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(this.i).setProgress(this.m, this.n, this.o);
        IconCompat iconCompat = this.h;
        builder.setLargeIcon(iconCompat == null ? null : t6b.N(iconCompat, context));
        builder.setSubText(null).setUsesChronometer(false).setPriority(this.j);
        for (pd7 pd7Var : this.b) {
            IconCompat iconCompatB = pd7Var.b;
            if (iconCompatB == null && (i2 = pd7Var.f) != 0) {
                iconCompatB = IconCompat.b(i2);
                pd7Var.b = iconCompatB;
            }
            boolean z = pd7Var.d;
            Bundle bundle = pd7Var.a;
            Notification.Action.Builder builder2 = new Notification.Action.Builder((Icon) (iconCompatB != null ? t6b.N(iconCompatB, r8) : r8), pd7Var.g, pd7Var.h);
            bt8[] bt8VarArr = pd7Var.c;
            if (bt8VarArr != null) {
                int length = bt8VarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                r16 = r8;
                if (bt8VarArr.length > 0) {
                    bt8 bt8Var = bt8VarArr[0];
                    throw r16;
                }
                for (int i4 = 0; i4 < length; i4++) {
                    builder2.addRemoteInput(remoteInputArr[i4]);
                }
            } else {
                r16 = r8;
            }
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            builder2.setAllowGeneratedReplies(z);
            bundle2.putInt("android.support.action.semanticAction", 0);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 28) {
                yi2.n(builder2);
            }
            if (i5 >= 29) {
                we0.r(builder2);
            }
            if (i5 >= 31) {
                sl.g(builder2);
            }
            if (i5 >= 37) {
                il.a(builder2);
                il.d(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", pd7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) kh9Var.E).addAction(builder2.build());
            r8 = r16;
        }
        ?? r17 = r8;
        Bundle bundle3 = this.r;
        if (bundle3 != null) {
            ((Bundle) kh9Var.G).putAll(bundle3);
        }
        ((Notification.Builder) kh9Var.E).setShowWhen(this.k);
        ((Notification.Builder) kh9Var.E).setLocalOnly(this.p);
        ((Notification.Builder) kh9Var.E).setGroup(r17);
        ((Notification.Builder) kh9Var.E).setSortKey(r17);
        ((Notification.Builder) kh9Var.E).setGroupSummary(false);
        ((Notification.Builder) kh9Var.E).setCategory(this.q);
        ((Notification.Builder) kh9Var.E).setColor(this.s);
        ((Notification.Builder) kh9Var.E).setVisibility(this.t);
        ((Notification.Builder) kh9Var.E).setPublicVersion(null);
        ((Notification.Builder) kh9Var.E).setSound(notification.sound, notification.audioAttributes);
        int i6 = Build.VERSION.SDK_INT;
        ArrayList arrayList2 = this.x;
        ArrayList arrayList3 = this.c;
        if (i6 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    throw dl4.f(it);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    mj0 mj0Var = new mj0(arrayList2.size() + arrayList.size());
                    mj0Var.addAll(arrayList);
                    mj0Var.addAll(arrayList2);
                    arrayList2 = new ArrayList(mj0Var);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((Notification.Builder) kh9Var.E).addPerson((String) it2.next());
            }
        }
        ArrayList arrayList4 = this.d;
        if (arrayList4.size() > 0) {
            Bundle bundle4 = this.r;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                this.r = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i7 = 0;
            while (i7 < arrayList4.size()) {
                String string = Integer.toString(i7);
                pd7 pd7Var2 = (pd7) arrayList4.get(i7);
                Bundle bundle8 = new Bundle();
                IconCompat iconCompatB2 = pd7Var2.b;
                if (iconCompatB2 == null && (i = pd7Var2.f) != 0) {
                    iconCompatB2 = IconCompat.b(i);
                    pd7Var2.b = iconCompatB2;
                }
                Bundle bundle9 = pd7Var2.a;
                bundle8.putInt("icon", iconCompatB2 != null ? iconCompatB2.c() : i3);
                bundle8.putCharSequence("title", pd7Var2.g);
                bundle8.putParcelable("actionIntent", pd7Var2.h);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean("android.support.allowGeneratedReplies", pd7Var2.d);
                bundle8.putBundle("extras", bundle10);
                bt8[] bt8VarArr2 = pd7Var2.c;
                if (bt8VarArr2 == null) {
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[bt8VarArr2.length];
                    if (bt8VarArr2.length > 0) {
                        bt8 bt8Var2 = bt8VarArr2[0];
                        throw null;
                    }
                }
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", pd7Var2.e);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
                i7++;
                i3 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle11 = this.r;
            if (bundle11 == null) {
                bundle11 = new Bundle();
                this.r = bundle11;
            }
            bundle11.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) kh9Var.G).putBundle("android.car.EXTENSIONS", bundle6);
        }
        ((Notification.Builder) kh9Var.E).setExtras(this.r);
        ((Notification.Builder) kh9Var.E).setRemoteInputHistory(null);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            ua0.n((Notification.Builder) kh9Var.E);
            ua0.p((Notification.Builder) kh9Var.E);
            ua0.q((Notification.Builder) kh9Var.E);
            ua0.r((Notification.Builder) kh9Var.E);
            ua0.o((Notification.Builder) kh9Var.E);
            if (!TextUtils.isEmpty(this.u)) {
                ((Notification.Builder) kh9Var.E).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i8 >= 28) {
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                throw dl4.f(it3);
            }
        }
        if (i8 >= 29) {
            we0.p((Notification.Builder) kh9Var.E, this.v);
            we0.q((Notification.Builder) kh9Var.E);
        }
        if (i8 >= 36) {
            m5.e((Notification.Builder) kh9Var.E);
        }
        ud7 ud7Var = (ud7) kh9Var.F;
        y5c y5cVar = ud7Var.l;
        if (y5cVar != null) {
            y5cVar.k0(kh9Var);
        }
        int i9 = Build.VERSION.SDK_INT;
        Notification.Builder builder3 = (Notification.Builder) kh9Var.E;
        Notification notificationBuild = i9 >= 26 ? builder3.build() : builder3.build();
        if (y5cVar != null) {
            ud7Var.l.getClass();
            Bundle bundle12 = notificationBuild.extras;
            if (bundle12 != null && (strU0 = y5cVar.u0()) != null) {
                bundle12.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strU0);
            }
        }
        return notificationBuild;
    }

    public final void d(int i, boolean z) {
        Notification notification = this.w;
        if (z) {
            notification.flags |= i;
        } else {
            notification.flags &= ~i;
        }
    }

    public final void e(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.b = bitmap;
            iconCompat = iconCompat2;
        }
        this.h = iconCompat;
    }

    public final void f(y5c y5cVar) {
        if (this.l != y5cVar) {
            this.l = y5cVar;
            if (((ud7) y5cVar.D) != this) {
                y5cVar.D = this;
                f(y5cVar);
            }
        }
    }
}
