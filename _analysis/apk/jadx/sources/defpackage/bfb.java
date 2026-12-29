package defpackage;

import com.darkdeveloper.kawaiianimes.db.UserDataQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bfb implements vd4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ bfb(byte b) {
        this.D = b;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        switch (this.D) {
            case 0:
                return UserDataQueries.deleteAllProgressForUser$lambda$1((vd4) obj);
            case 1:
                return UserDataQueries.migrateProgress$lambda$1((vd4) obj);
            case 2:
                return UserDataQueries.trimSearchedAnimes$lambda$0((vd4) obj);
            case 3:
                return UserDataQueries.deleteAllWatchingForUser$lambda$1((vd4) obj);
            case 4:
                return Long.valueOf(UserDataQueries.hasAnyLocalLists$lambda$0((lz9) obj));
            case 5:
                return Long.valueOf(UserDataQueries.countGuestViews$lambda$0((lz9) obj));
            case 6:
                return UserDataQueries.deleteAllWatchLaterForUser$lambda$1((vd4) obj);
            case 7:
                return UserDataQueries.insertSearchedAnime$lambda$1((vd4) obj);
            case 8:
                return UserDataQueries.deleteGuestView$lambda$0((vd4) obj);
            case 9:
                return UserDataQueries.deleteAllViewsForUser$lambda$1((vd4) obj);
            case 10:
                return Long.valueOf(UserDataQueries.countGuestFavorites$lambda$0((lz9) obj));
            case 11:
                return Long.valueOf(UserDataQueries.isFavorite$lambda$0((lz9) obj));
            case 12:
                return UserDataQueries.deleteProgressByAnime$lambda$1((vd4) obj);
            case 13:
                return UserDataQueries.unmarkEpisodeViewed$lambda$1((vd4) obj);
            case 14:
                return Boolean.valueOf(UserDataQueries.isEpisodeViewed$lambda$0((lz9) obj));
            case 15:
                return UserDataQueries.migrateViews$lambda$1((vd4) obj);
            case 16:
                return UserDataQueries.deleteSearchedAnime$lambda$1((vd4) obj);
            case 17:
                return UserDataQueries.deleteGuestProgress$lambda$0((vd4) obj);
            case 18:
                return UserDataQueries.deleteGuestConflictsProgress$lambda$1((vd4) obj);
            case 19:
                return Long.valueOf(UserDataQueries.countGuestData$lambda$0((lz9) obj));
            case 20:
                return UserDataQueries.upsertProgress$lambda$1((vd4) obj);
            case 21:
                return UserDataQueries.insertFavorite$lambda$1((vd4) obj);
            case 22:
                return UserDataQueries.migrateWatching$lambda$1((vd4) obj);
            case 23:
                return UserDataQueries.deleteView$lambda$1((vd4) obj);
            case 24:
                return UserDataQueries.deleteGuestViewed$lambda$0((vd4) obj);
            case 25:
                return UserDataQueries.migrateWatchLater$lambda$1((vd4) obj);
            case 26:
                return UserDataQueries.migrateViewedEpisodes$lambda$1((vd4) obj);
            case 27:
                return Long.valueOf(UserDataQueries.countGuestWatching$lambda$0((lz9) obj));
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                return UserDataQueries.migrateFavorites$lambda$1((vd4) obj);
            default:
                return UserDataQueries.deleteWatching$lambda$1((vd4) obj);
        }
    }
}
