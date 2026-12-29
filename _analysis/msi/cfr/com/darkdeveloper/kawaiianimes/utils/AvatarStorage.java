/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.io.FilesKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/AvatarStorage;", "", "<init>", "()V", "avatarsDir", "Ljava/io/File;", "getAvatarsDir", "()Ljava/io/File;", "avatarsDir$delegate", "Lkotlin/Lazy;", "saveAvatar", "", "userId", "", "bytes", "", "(I[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvatarPath", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nAvatarStorage.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarStorage.desktop.kt\ncom/darkdeveloper/kawaiianimes/utils/AvatarStorage\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n16144#2,2:33\n3938#2:35\n4474#2,2:36\n2329#3,14:38\n1#4:52\n*S KotlinDebug\n*F\n+ 1 AvatarStorage.desktop.kt\ncom/darkdeveloper/kawaiianimes/utils/AvatarStorage\n*L\n14#1:33,2\n27#1:35\n27#1:36,2\n28#1:38,14\n*E\n"})
public final class AvatarStorage {
    public static final AvatarStorage INSTANCE = new AvatarStorage();
    private static final Lazy avatarsDir$delegate = LazyKt.lazy(AvatarStorage::avatarsDir_delegate$lambda$0);

    private AvatarStorage() {
    }

    private static File getAvatarsDir() {
        Lazy lazy = avatarsDir$delegate;
        return (File)lazy.getValue();
    }

    /*
     * WARNING - void declaration
     */
    public final Object saveAvatar$502fdd4b$4b9c646e(int userId, byte[] bytes) {
        void var1_2;
        void var2_3;
        void var3_6;
        File[] fileArray = AvatarStorage.getAvatarsDir().listFiles();
        if (fileArray != null) {
            File[] $this$forEach$iv = fileArray;
            int n = $this$forEach$iv.length;
            for (int i = 0; i < n; ++i) {
                File file;
                File it = file = $this$forEach$iv[i];
                String string2 = file.getName();
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getName(...)");
                if (!StringsKt.startsWith$default((String)string2, (String)(userId + "_"), (boolean)false, (int)2, null) && !Intrinsics.areEqual((Object)it.getName(), (Object)(userId + ".jpg"))) continue;
                it.delete();
            }
        }
        long timestamp = System.currentTimeMillis();
        File file = new File(AvatarStorage.getAvatarsDir(), userId + "_" + (long)var3_6 + ".jpg");
        FilesKt.writeBytes((File)file, (byte[])var2_3);
        String string3 = var1_2.toURI().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toString(...)");
        return string3;
    }

    /*
     * WARNING - void declaration
     */
    public final String getAvatarPath(int userId) {
        File file;
        File file2;
        File[] fileArray = AvatarStorage.getAvatarsDir().listFiles();
        if (fileArray != null) {
            Object v2;
            File it;
            Iterable $this$filterTo$iv$iv;
            File[] fileArray2 = fileArray;
            fileArray2 = fileArray;
            Collection destination$iv$iv = new ArrayList();
            for (void element$iv$iv : $this$filterTo$iv$iv) {
                it = element$iv$iv;
                String string2 = element$iv$iv.getName();
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getName(...)");
                if (!(StringsKt.startsWith$default((String)string2, (String)(userId + "_"), (boolean)false, (int)2, null) || Intrinsics.areEqual((Object)it.getName(), (Object)(userId + ".jpg")))) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$filterTo$iv$iv = (List)destination$iv$iv;
            Iterator iterator$iv = $this$filterTo$iv$iv.iterator();
            if (!iterator$iv.hasNext()) {
                v2 = null;
            } else {
                Object maxElem$iv = iterator$iv.next();
                if (!iterator$iv.hasNext()) {
                    v2 = maxElem$iv;
                } else {
                    void var3_4;
                    it = (File)maxElem$iv;
                    long maxValue$iv = it.lastModified();
                    do {
                        Object e$iv;
                        File file3;
                        long v$iv;
                        if (maxValue$iv >= (v$iv = (file3 = (File)(e$iv = iterator$iv.next())).lastModified())) continue;
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    } while (iterator$iv.hasNext());
                    v2 = var3_4;
                }
            }
            file2 = v2;
        } else {
            file2 = file = null;
        }
        if (file2 != null && file.exists()) {
            void var1_2;
            return var1_2.toURI().toString();
        }
        return null;
    }

    private static final File avatarsDir_delegate$lambda$0() {
        File file;
        String userHome = System.getProperty("user.home");
        File file2 = file = new File((String)((Object)file), ".kawaiianimes/avatars");
        file.mkdirs();
        return file;
    }
}

