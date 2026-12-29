package com.darkdeveloper.kawaiianimes.data.local;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path;

/* JADX INFO: compiled from: DataStoreFactory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DataStoreFactoryKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"DATA_STORE_FILE_NAME", "", "createDataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "path", "KawaiiAnimesKMP:composeApp"})
public final class DataStoreFactoryKt {
    private static final String DATA_STORE_FILE_NAME = "kawaii_prefs.preferences_pb";

    public static final DataStore<Preferences> createDataStore(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return PreferenceDataStoreFactory.createWithPath$default(PreferenceDataStoreFactory.INSTANCE, new ReplaceFileCorruptionHandler(DataStoreFactoryKt::createDataStore$lambda$0), (List) null, (CoroutineScope) null, () -> {
            return createDataStore$lambda$1(r4);
        }, 6, (Object) null);
    }

    private static final Preferences createDataStore$lambda$0(CorruptionException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PreferencesFactory.createEmpty();
    }

    private static final Path createDataStore$lambda$1(String $path) {
        return Path.Companion.get$default(Path.Companion, $path + "/kawaii_prefs.preferences_pb", false, 1, (Object) null);
    }
}
