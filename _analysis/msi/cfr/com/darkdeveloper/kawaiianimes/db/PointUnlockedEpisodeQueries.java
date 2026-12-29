/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.Query
 *  app.cash.sqldelight.Query$Listener
 *  app.cash.sqldelight.TransacterImpl
 *  app.cash.sqldelight.db.QueryResult
 *  app.cash.sqldelight.db.SqlCursor
 *  app.cash.sqldelight.db.SqlDriver
 *  app.cash.sqldelight.db.SqlPreparedStatement
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000e\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "isPointUnlocked", "Lapp/cash/sqldelight/Query;", "", "episode_id", "", "markPointUnlocked", "Lapp/cash/sqldelight/db/QueryResult;", "unlocked_at", "(Ljava/lang/Long;J)Lapp/cash/sqldelight/db/QueryResult;", "IsPointUnlockedQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class PointUnlockedEpisodeQueries
extends TransacterImpl {
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public PointUnlockedEpisodeQueries(SqlDriver driver) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        super((SqlDriver)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Boolean> isPointUnlocked(long episode_id) {
        void var1_1;
        return new IsPointUnlockedQuery(this, (long)var1_1, PointUnlockedEpisodeQueries::isPointUnlocked$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> markPointUnlocked(Long episode_id, long unlocked_at) {
        void var1_1;
        void var2_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(41633884), "INSERT OR IGNORE INTO PointUnlockedEpisodeEntity(episode_id, unlocked_at)\nVALUES (?, ?)", 2, arg_0 -> PointUnlockedEpisodeQueries.markPointUnlocked$lambda$0(episode_id, (long)var2_2, arg_0));
        this.notifyQueries(41633884, PointUnlockedEpisodeQueries::markPointUnlocked$lambda$1);
        return var1_1;
    }

    private static final boolean isPointUnlocked$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Boolean bl = sqlCursor.getBoolean(0);
        Intrinsics.checkNotNull((Object)bl);
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit markPointUnlocked$lambda$0(Long $episode_id, long $unlocked_at, SqlPreparedStatement $this$execute) {
        void var1_1;
        void var3_2;
        Long l;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, l);
        var3_2.bindLong(1, Long.valueOf((long)var1_1));
        return Unit.INSTANCE;
    }

    private static final Unit markPointUnlocked$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"PointUnlockedEpisodeEntity");
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries$IsPointUnlockedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeQueries;JLkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsPointUnlockedQuery<T>
    extends Query<T> {
        private final long episode_id;
        private /* synthetic */ PointUnlockedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public IsPointUnlockedQuery(PointUnlockedEpisodeQueries this$0, long episode_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.episode_id = var2_2;
        }

        private long getEpisode_id() {
            return this.episode_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PointUnlockedEpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "PointUnlockedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-871453025), "SELECT EXISTS(\n    SELECT 1\n    FROM PointUnlockedEpisodeEntity\n    WHERE episode_id = ?\n)", (Function1)var1_1, 1, arg_0 -> IsPointUnlockedQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "PointUnlockedEpisode.sq:isPointUnlocked";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(IsPointUnlockedQuery this$0, SqlPreparedStatement $this$executeQuery) {
            IsPointUnlockedQuery isPointUnlockedQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindLong(0, Long.valueOf(isPointUnlockedQuery.episode_id));
            return Unit.INSTANCE;
        }
    }
}

