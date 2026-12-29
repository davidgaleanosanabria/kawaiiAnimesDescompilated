package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Insets;
import android.graphics.drawable.Icon;
import android.media.MediaRoute2Info;
import android.media.RouteDiscoveryPreference;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k5 {
    public static Icon a(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static void b(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        str.getClass();
        sQLiteDatabase.execPerConnectionSQL(str, objArr);
    }

    public static String c(Context context) {
        return context.getAttributionTag();
    }

    public static void d(int i) {
        SdkExtensions.getExtensionVersion(i);
    }

    public static ArrayList e(List list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoD = xp6.d(it.next());
            if (mediaRoute2InfoD != null) {
                arrayList.add(mediaRoute2InfoD.getId());
            }
        }
        return arrayList;
    }

    public static CharSequence f(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static Insets g(DisplayCutout displayCutout) {
        return displayCutout.getWaterfallInsets();
    }

    public static void h(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }

    public static void i(Window window, boolean z) {
        window.setDecorFitsSystemWindows(z);
    }

    public static void j(View view) {
        view.setImportantForContentCapture(1);
    }

    public static void k(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    public static void l(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }

    public static RouteDiscoveryPreference m(gq6 gq6Var) {
        gq6Var.a();
        nq6 nq6Var = gq6Var.c;
        nq6Var.a();
        if (nq6Var.b.contains(null)) {
            g5.B();
            return new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        }
        boolean zB = gq6Var.b();
        ArrayList arrayList = new ArrayList();
        gq6Var.a();
        for (String str : gq6Var.c.c()) {
            str.getClass();
            switch (str) {
                case "android.media.intent.category.REMOTE_PLAYBACK":
                    str = "android.media.route.feature.REMOTE_PLAYBACK";
                    break;
                case "android.media.intent.category.LIVE_AUDIO":
                    str = "android.media.route.feature.LIVE_AUDIO";
                    break;
                case "android.media.intent.category.LIVE_VIDEO":
                    str = "android.media.route.feature.LIVE_VIDEO";
                    break;
                case "android.media.intent.category.REMOTE_AUDIO_PLAYBACK":
                    str = "android.media.route.feature.REMOTE_AUDIO_PLAYBACK";
                    break;
                case "android.media.intent.category.REMOTE_VIDEO_PLAYBACK":
                    str = "android.media.route.feature.REMOTE_VIDEO_PLAYBACK";
                    break;
            }
            arrayList.add(str);
        }
        return new RouteDiscoveryPreference.Builder(arrayList, zB).build();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d5  */
    public static fq6 n(MediaRoute2Info mediaRoute2Info) {
        int i;
        ArrayList<String> stringArrayList;
        if (mediaRoute2Info != null) {
            fk0 fk0Var = new fk0(mediaRoute2Info.getId(), mediaRoute2Info.getName().toString());
            Bundle bundle = (Bundle) fk0Var.D;
            bundle.putInt("connectionState", mediaRoute2Info.getConnectionState());
            bundle.putInt("volumeHandling", mediaRoute2Info.getVolumeHandling());
            bundle.putInt("volumeMax", mediaRoute2Info.getVolumeMax());
            bundle.putInt("volume", mediaRoute2Info.getVolume());
            Bundle extras = mediaRoute2Info.getExtras();
            if (extras == null) {
                bundle.putBundle("extras", null);
            } else {
                bundle.putBundle("extras", new Bundle(extras));
            }
            bundle.putBoolean("enabled", true);
            bundle.putBoolean("canDisconnect", false);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                bundle.putStringArrayList("deduplicationIds", new ArrayList<>(x4.d(mediaRoute2Info)));
                int iF = x4.f(mediaRoute2Info);
                i = 2;
                if (iF == 2) {
                    i = 12;
                } else if (iF == 3) {
                    i = 13;
                } else if (iF == 4) {
                    i = 14;
                } else if (iF == 22) {
                    i = 20;
                } else if (iF == 23) {
                    i = 21;
                } else if (iF == 26) {
                    i = 22;
                } else if (iF == 29) {
                    i = 24;
                } else if (iF != 2000) {
                    switch (iF) {
                        case 8:
                            i = 3;
                            break;
                        case 9:
                            i = 16;
                            break;
                        case 10:
                            i = 23;
                            break;
                        case 11:
                            i = 17;
                            break;
                        case 12:
                            i = 18;
                            break;
                        case 13:
                            i = 19;
                            break;
                        default:
                            switch (iF) {
                                case 1001:
                                    i = 1;
                                    break;
                                case 1002:
                                    break;
                                case 1003:
                                    i = 4;
                                    break;
                                case 1004:
                                    i = 5;
                                    break;
                                case 1005:
                                    i = 6;
                                    break;
                                case 1006:
                                    i = 7;
                                    break;
                                case 1007:
                                    i = 8;
                                    break;
                                case 1008:
                                    i = 9;
                                    break;
                                case 1009:
                                    i = 10;
                                    break;
                                case 1010:
                                    i = 11;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                            break;
                    }
                } else {
                    i = 1000;
                }
            } else {
                i = 0;
            }
            if (i2 >= 36) {
                if ((i2 < 36 ? 100000 * i2 : Build.VERSION.SDK_INT_FULL) >= 3600001) {
                    uq6.a(fk0Var, mediaRoute2Info);
                }
            }
            CharSequence description = mediaRoute2Info.getDescription();
            if (description != null) {
                bundle.putString("status", description.toString());
            }
            Uri iconUri = mediaRoute2Info.getIconUri();
            if (iconUri != null) {
                bundle.putString("iconUri", iconUri.toString());
            }
            Bundle extras2 = mediaRoute2Info.getExtras();
            if (extras2 != null && extras2.containsKey("androidx.mediarouter.media.KEY_EXTRAS") && extras2.containsKey("androidx.mediarouter.media.KEY_DEVICE_TYPE") && extras2.containsKey("androidx.mediarouter.media.KEY_CONTROL_FILTERS")) {
                Bundle bundle2 = extras2.getBundle("androidx.mediarouter.media.KEY_EXTRAS");
                if (bundle2 == null) {
                    bundle.putBundle("extras", null);
                } else {
                    bundle.putBundle("extras", new Bundle(bundle2));
                }
                if (i == 0) {
                    i = extras2.getInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", 0);
                }
                bundle.putInt("deviceType", i);
                bundle.putInt("playbackType", extras2.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
                ArrayList arrayListE = i2 >= 34 ? l5.e(extras2, "androidx.mediarouter.media.KEY_CONTROL_FILTERS", IntentFilter.class) : extras2.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
                if (arrayListE != null) {
                    fk0Var.l(arrayListE);
                }
                List features = mediaRoute2Info.getFeatures();
                if (features.contains("android.media.route.feature.REMOTE_DYNAMIC_GROUP_ROUTE")) {
                    bundle.putBoolean("isDynamicGroupRoute", true);
                }
                if (features.contains("android.media.route.feature.REMOTE_GROUP_PLAYBACK") && (stringArrayList = extras2.getStringArrayList("androidx.mediarouter.media.KEY_GROUP_MEMBER_IDS")) != null && !stringArrayList.isEmpty()) {
                    fk0Var.u(stringArrayList);
                }
                return fk0Var.w();
            }
        }
        return null;
    }
}
