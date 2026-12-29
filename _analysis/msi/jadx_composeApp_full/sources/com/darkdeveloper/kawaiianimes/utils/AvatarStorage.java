package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AvatarStorage.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/AvatarStorage.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/AvatarStorage;", "", "<init>", "()V", "avatarsDir", "Ljava/io/File;", "getAvatarsDir", "()Ljava/io/File;", "avatarsDir$delegate", "Lkotlin/Lazy;", "saveAvatar", "", "userId", "", "bytes", "", "(I[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvatarPath", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAvatarStorage.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarStorage.desktop.kt\ncom/darkdeveloper/kawaiianimes/utils/AvatarStorage\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n16144#2,2:33\n3938#2:35\n4474#2,2:36\n2329#3,14:38\n1#4:52\n*S KotlinDebug\n*F\n+ 1 AvatarStorage.desktop.kt\ncom/darkdeveloper/kawaiianimes/utils/AvatarStorage\n*L\n14#1:33,2\n27#1:35\n27#1:36,2\n28#1:38,14\n*E\n"})
public final class AvatarStorage {
    public static final AvatarStorage INSTANCE = new AvatarStorage();

    /* JADX INFO: renamed from: avatarsDir$delegate, reason: from kotlin metadata */
    private static final Lazy avatarsDir = LazyKt.lazy(AvatarStorage::avatarsDir_delegate$lambda$0);

    private AvatarStorage() {
    }

    private static File getAvatarsDir() {
        return (File) avatarsDir.getValue();
    }

    private static final File avatarsDir_delegate$lambda$0() {
        String userHome = System.getProperty("user.home");
        File file = new File(userHome, ".kawaiianimes/avatars");
        file.mkdirs();
        return file;
    }

    public final Object saveAvatar$502fdd4b$4b9c646e(int userId, byte[] bytes) {
        File[] fileArrListFiles = getAvatarsDir().listFiles();
        if (fileArrListFiles != null) {
            for (File it : fileArrListFiles) {
                String name = it.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.startsWith$default(name, userId + "_", false, 2, (Object) null) || Intrinsics.areEqual(it.getName(), userId + ".jpg")) {
                    it.delete();
                }
            }
        }
        long timestamp = System.currentTimeMillis();
        File file = new File(getAvatarsDir(), userId + "_" + timestamp + ".jpg");
        FilesKt.writeBytes(file, bytes);
        String string = file.toURI().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getAvatarPath(int userId) {
        File file;
        Object obj;
        File[] fileArrListFiles = getAvatarsDir().listFiles();
        if (fileArrListFiles != null) {
            Collection destination$iv$iv = new ArrayList();
            for (File it : fileArrListFiles) {
                String name = it.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.startsWith$default(name, userId + "_", false, 2, (Object) null) || Intrinsics.areEqual(it.getName(), userId + ".jpg")) {
                    destination$iv$iv.add(it);
                }
            }
            Iterator iterator$iv = ((List) destination$iv$iv).iterator();
            if (iterator$iv.hasNext()) {
                Object maxElem$iv = iterator$iv.next();
                if (iterator$iv.hasNext()) {
                    long maxValue$iv = ((File) maxElem$iv).lastModified();
                    do {
                        Object e$iv = iterator$iv.next();
                        long v$iv = ((File) e$iv).lastModified();
                        if (maxValue$iv < v$iv) {
                            maxElem$iv = e$iv;
                            maxValue$iv = v$iv;
                        }
                    } while (iterator$iv.hasNext());
                    obj = maxElem$iv;
                } else {
                    obj = maxElem$iv;
                }
            } else {
                obj = null;
            }
            file = (File) obj;
        } else {
            file = null;
        }
        File file2 = file;
        if (file == null || !file2.exists()) {
            return null;
        }
        return file2.toURI().toString();
    }
}
