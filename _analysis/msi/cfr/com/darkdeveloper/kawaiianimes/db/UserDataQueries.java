/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.ColumnAdapter
 *  app.cash.sqldelight.Query
 *  app.cash.sqldelight.Query$Listener
 *  app.cash.sqldelight.QueryKt
 *  app.cash.sqldelight.TransacterImpl
 *  app.cash.sqldelight.db.QueryResult
 *  app.cash.sqldelight.db.SqlCursor
 *  app.cash.sqldelight.db.SqlDriver
 *  app.cash.sqldelight.db.SqlDriver$DefaultImpls
 *  app.cash.sqldelight.db.SqlPreparedStatement
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function11
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.functions.Function7
 *  kotlin.jvm.functions.Function8
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.QueryKt;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.MaxFavoriteUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.MaxProgressUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.MaxViewUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.MaxWatchLaterUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.MaxWatchingUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.SearchedAnimeEntity;
import com.darkdeveloper.kawaiianimes.db.SelectFavoritesForSync;
import com.darkdeveloper.kawaiianimes.db.SelectFavoritesWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectKeepWatchingWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectSearchedAnimes;
import com.darkdeveloper.kawaiianimes.db.SelectViewsForSync;
import com.darkdeveloper.kawaiianimes.db.SelectViewsWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectWatchLaterForSync;
import com.darkdeveloper.kawaiianimes.db.SelectWatchLaterWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectWatchingForSync;
import com.darkdeveloper.kawaiianimes.db.SelectWatchingWithAnime;
import com.darkdeveloper.kawaiianimes.db.UserDataQueries;
import com.darkdeveloper.kawaiianimes.db.UserFavorite;
import com.darkdeveloper.kawaiianimes.db.UserView;
import com.darkdeveloper.kawaiianimes.db.UserWatchLater;
import com.darkdeveloper.kawaiianimes.db.UserWatching;
import com.darkdeveloper.kawaiianimes.db.ViewedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.WatchProgressEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:@\u009e\u0001\u009f\u0001\u00a0\u0001\u00a1\u0001\u00a2\u0001\u00a3\u0001\u00a4\u0001\u00a5\u0001\u00a6\u0001\u00a7\u0001\u00a8\u0001\u00a9\u0001\u00aa\u0001\u00ab\u0001\u00ac\u0001\u00ad\u0001\u00ae\u0001\u00af\u0001\u00b0\u0001\u00b1\u0001\u00b2\u0001\u00b3\u0001\u00b4\u0001\u00b5\u0001\u00b6\u0001\u00b7\u0001\u00b8\u0001\u00b9\u0001\u00ba\u0001\u00bb\u0001\u00bc\u0001\u00bd\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0014\u0010\u0015J,\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001aJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJV\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H 0#J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020)0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJC\u0010+\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020.0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u00101\u001a\u00020\u001aJV\u00102\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H 0#J\u0014\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJC\u00105\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u00105\u001a\b\u0012\u0004\u0012\u0002060\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJV\u00108\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H 0#J\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002090\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJC\u0010;\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJV\u0010>\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H 0#J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJC\u0010A\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u00c5\u0001\u0010C\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2\u00a4\u0001\u0010\"\u001a\u009f\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002H 0DJ\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020J0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u00c5\u0001\u0010K\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2\u00a4\u0001\u0010\"\u001a\u009f\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002H 0DJ\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u00c5\u0001\u0010M\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2\u00a4\u0001\u0010\"\u001a\u009f\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002H 0DJ\u0014\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u00c5\u0001\u0010O\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2\u00a4\u0001\u0010\"\u001a\u009f\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002H 0DJ\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u009b\u0002\u0010Q\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u00101\u001a\u00020\u001a2\u00fa\u0001\u0010\"\u001a\u00f5\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110W\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(Y\u0012\u0015\u0012\u0013\u0018\u00010\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(Z\u0012\u0004\u0012\u0002H 0RJ\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020[0\u00172\u0006\u00101\u001a\u00020\u001aJ\u00de\u0001\u0010\\\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u00b5\u0001\u0010\"\u001a\u00b0\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110W\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0004\u0012\u0002H 0]J\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020^0\u00172\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u00de\u0001\u0010_\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u00b5\u0001\u0010\"\u001a\u00b0\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110W\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0004\u0012\u0002H 0]J\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u00d6\u0001\u0010`\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u00101\u001a\u00020\u001a2\u00b5\u0001\u0010\"\u001a\u00b0\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110W\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0004\u0012\u0002H 0]J\u0014\u0010`\u001a\b\u0012\u0004\u0012\u00020^0\u00172\u0006\u00101\u001a\u00020\u001aJ$\u0010a\u001a\b\u0012\u0004\u0012\u00020W0\u00172\u0006\u0010b\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001a2\u0006\u0010c\u001a\u00020\u001aJC\u0010d\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010f\u001a\b\u0012\u0004\u0012\u00020W0\u00172\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0082\u0001\u0010h\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010i\u001a\u00020\u00182b\u0010\"\u001a^\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(k\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(l\u0012\u0004\u0012\u0002H 0jJ\u0014\u0010h\u001a\b\u0012\u0004\u0012\u00020m0\u00172\u0006\u0010n\u001a\u00020\u0018J\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u00d6\u0001\u0010u\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2\u00b5\u0001\u0010\"\u001a\u00b0\u0001\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110'\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110W\u00a2\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0004\u0012\u0002H 0]J\u0014\u0010u\u001a\b\u0012\u0004\u0012\u00020^0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ$\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001c\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ$\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001c\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ$\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001c\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ%\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0015\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ&\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010c\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001a2\u0007\u0010\u0084\u0001\u001a\u00020'JM\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020\u00182\u0006\u0010V\u001a\u00020\u00182\u0006\u0010X\u001a\u00020W2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u001d\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0015\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ.\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0007\u0010\u008a\u0001\u001a\u00020'J\u001d\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ%\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\u0006\u0010k\u001a\u00020'\u00a2\u0006\u0003\u0010\u008d\u0001J\u0015\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001aJ\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\u0015\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ\u001d\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u0015\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ\u001e\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0007\u0010\u008a\u0001\u001a\u00020'J\r\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000e\b\u00bf\u0001\u0012\t\b\u00c0\u0001\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u00be\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "UserFavoriteAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserFavorite$Adapter;", "UserWatchingAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatching$Adapter;", "UserViewAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserView$Adapter;", "UserWatchLaterAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;", "WatchProgressEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "ViewedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;", "SearchedAnimeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/UserFavorite$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserWatching$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserView$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;)V", "hasAnyLocalLists", "Lapp/cash/sqldelight/Query;", "", "user_id", "", "user_id_", "user_id__", "user_id___", "selectFavorites", "selectFavoritesForSync", "T", "", "mapper", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "anime_id", "", "updated_at", "Lcom/darkdeveloper/kawaiianimes/db/SelectFavoritesForSync;", "isFavorite", "maxFavoriteUpdatedAt", "Lkotlin/Function1;", "MAX", "Lcom/darkdeveloper/kawaiianimes/db/MaxFavoriteUpdatedAt;", "selectWatching", "selectFollowedAnimeIds", "userId", "selectWatchingForSync", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchingForSync;", "isWatching", "maxWatchingUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/MaxWatchingUpdatedAt;", "selectViews", "selectViewsForSync", "Lcom/darkdeveloper/kawaiianimes/db/SelectViewsForSync;", "isView", "maxViewUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/MaxViewUpdatedAt;", "selectWatchLater", "selectWatchLaterForSync", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchLaterForSync;", "isWatchLater", "maxWatchLaterUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/MaxWatchLaterUpdatedAt;", "selectFavoritesWithAnime", "Lkotlin/Function7;", "anime_name", "anime_name_alternative", "anime_poster", "anime_type", "episode_count", "Lcom/darkdeveloper/kawaiianimes/db/SelectFavoritesWithAnime;", "selectWatchingWithAnime", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchingWithAnime;", "selectViewsWithAnime", "Lcom/darkdeveloper/kawaiianimes/db/SelectViewsWithAnime;", "selectWatchLaterWithAnime", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchLaterWithAnime;", "selectKeepWatchingWithAnime", "Lkotlin/Function11;", "episode_id", "episode_number", "position_ms", "duration_ms", "", "completed", "anime_banner", "next_episode_number", "Lcom/darkdeveloper/kawaiianimes/db/SelectKeepWatchingWithAnime;", "selectProgressByEpisode", "Lkotlin/Function8;", "Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity;", "selectProgressByAnime", "getLatestProgressForSync", "shouldAutoCompleteAnime", "episodeId", "animeId", "maxProgressUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/MaxProgressUpdatedAt;", "isEpisodeViewed", "selectViewedEpisodeIds", "selectSearchedAnimes", "value", "Lkotlin/Function4;", "visited_at", "poster", "Lcom/darkdeveloper/kawaiianimes/db/SelectSearchedAnimes;", "value_", "countGuestData", "countGuestFavorites", "countGuestWatching", "countGuestViews", "countGuestWatchLater", "countGuestProgress", "getAllProgress", "insertFavorite", "Lapp/cash/sqldelight/db/QueryResult;", "deleteFavorite", "deleteAllFavoritesForUser", "insertWatching", "deleteWatching", "deleteAllWatchingForUser", "insertView", "deleteView", "deleteAllViewsForUser", "insertWatchLater", "deleteWatchLater", "deleteAllWatchLaterForUser", "deleteAnimeProgressBefore", "deletedAt", "upsertProgress", "deleteProgressByEpisode", "deleteProgressByAnime", "deleteAllProgressForUser", "markEpisodeViewed", "viewed_at", "unmarkEpisodeViewed", "insertSearchedAnime", "(Ljava/lang/Integer;Ljava/lang/String;)Lapp/cash/sqldelight/db/QueryResult;", "deleteSearchedAnime", "clearSearchedAnimes", "trimSearchedAnimes", "deleteGuestConflictsProgress", "migrateFavorites", "migrateWatching", "migrateViews", "migrateWatchLater", "migrateProgress", "migrateViewedEpisodes", "deleteGuestFavorite", "deleteGuestWatching", "deleteGuestView", "deleteGuestWatchLater", "deleteGuestProgress", "deleteGuestViewed", "HasAnyLocalListsQuery", "SelectFavoritesQuery", "SelectFavoritesForSyncQuery", "IsFavoriteQuery", "MaxFavoriteUpdatedAtQuery", "SelectWatchingQuery", "SelectFollowedAnimeIdsQuery", "SelectWatchingForSyncQuery", "IsWatchingQuery", "MaxWatchingUpdatedAtQuery", "SelectViewsQuery", "SelectViewsForSyncQuery", "IsViewQuery", "MaxViewUpdatedAtQuery", "SelectWatchLaterQuery", "SelectWatchLaterForSyncQuery", "IsWatchLaterQuery", "MaxWatchLaterUpdatedAtQuery", "SelectFavoritesWithAnimeQuery", "SelectWatchingWithAnimeQuery", "SelectViewsWithAnimeQuery", "SelectWatchLaterWithAnimeQuery", "SelectKeepWatchingWithAnimeQuery", "SelectProgressByEpisodeQuery", "SelectProgressByAnimeQuery", "GetLatestProgressForSyncQuery", "ShouldAutoCompleteAnimeQuery", "MaxProgressUpdatedAtQuery", "IsEpisodeViewedQuery", "SelectViewedEpisodeIdsQuery", "SelectSearchedAnimesQuery", "GetAllProgressQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nUserDataQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserDataQueries.kt\ncom/darkdeveloper/kawaiianimes/db/UserDataQueries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1818:1\n1#2:1819\n*E\n"})
public final class UserDataQueries
extends TransacterImpl {
    private final UserFavorite.Adapter UserFavoriteAdapter;
    private final UserWatching.Adapter UserWatchingAdapter;
    private final UserView.Adapter UserViewAdapter;
    private final UserWatchLater.Adapter UserWatchLaterAdapter;
    private final WatchProgressEntity.Adapter WatchProgressEntityAdapter;
    private final EpisodeEntity.Adapter EpisodeEntityAdapter;
    private final ViewedEpisodeEntity.Adapter ViewedEpisodeEntityAdapter;
    private final SearchedAnimeEntity.Adapter SearchedAnimeEntityAdapter;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public UserDataQueries(SqlDriver driver, UserFavorite.Adapter UserFavoriteAdapter, UserWatching.Adapter UserWatchingAdapter, UserView.Adapter UserViewAdapter, UserWatchLater.Adapter UserWatchLaterAdapter, WatchProgressEntity.Adapter WatchProgressEntityAdapter, EpisodeEntity.Adapter EpisodeEntityAdapter, ViewedEpisodeEntity.Adapter ViewedEpisodeEntityAdapter, SearchedAnimeEntity.Adapter SearchedAnimeEntityAdapter) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)UserFavoriteAdapter, (String)"UserFavoriteAdapter");
        Intrinsics.checkNotNullParameter((Object)UserWatchingAdapter, (String)"UserWatchingAdapter");
        Intrinsics.checkNotNullParameter((Object)UserViewAdapter, (String)"UserViewAdapter");
        Intrinsics.checkNotNullParameter((Object)UserWatchLaterAdapter, (String)"UserWatchLaterAdapter");
        Intrinsics.checkNotNullParameter((Object)WatchProgressEntityAdapter, (String)"WatchProgressEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)EpisodeEntityAdapter, (String)"EpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)ViewedEpisodeEntityAdapter, (String)"ViewedEpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)SearchedAnimeEntityAdapter, (String)"SearchedAnimeEntityAdapter");
        super((SqlDriver)var1_1);
        this.UserFavoriteAdapter = var2_2;
        this.UserWatchingAdapter = var3_3;
        this.UserViewAdapter = UserViewAdapter;
        this.UserWatchLaterAdapter = UserWatchLaterAdapter;
        this.WatchProgressEntityAdapter = WatchProgressEntityAdapter;
        this.EpisodeEntityAdapter = EpisodeEntityAdapter;
        this.ViewedEpisodeEntityAdapter = ViewedEpisodeEntityAdapter;
        this.SearchedAnimeEntityAdapter = SearchedAnimeEntityAdapter;
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> hasAnyLocalLists(int user_id, int user_id_, int user_id__, int user_id___) {
        void var3_3;
        void var2_2;
        void var1_1;
        return new HasAnyLocalListsQuery(this, (int)var1_1, (int)var2_2, (int)var3_3, user_id___, UserDataQueries::hasAnyLocalLists$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Integer> selectFavorites(int user_id) {
        void var1_1;
        return new SelectFavoritesQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectFavorites$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectFavoritesForSync(int user_id, Function2<? super Integer, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectFavoritesForSyncQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectFavoritesForSync$lambda$0((Function2)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectFavoritesForSync> selectFavoritesForSync(int user_id) {
        void var1_1;
        Function2 function2 = selectFavoritesForSync.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function2, (String)"mapper");
        return new SelectFavoritesForSyncQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectFavoritesForSync$lambda$0(function2, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> isFavorite(int anime_id, int user_id) {
        void var2_2;
        void var1_1;
        return new IsFavoriteQuery(this, (int)var1_1, (int)var2_2, UserDataQueries::isFavorite$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> maxFavoriteUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new MaxFavoriteUpdatedAtQuery(this, (int)var1_1, arg_0 -> UserDataQueries.maxFavoriteUpdatedAt$lambda$0((Function1)var2_2, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<MaxFavoriteUpdatedAt> maxFavoriteUpdatedAt(int user_id) {
        void var1_1;
        Function1 function1 = maxFavoriteUpdatedAt.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        return new MaxFavoriteUpdatedAtQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.maxFavoriteUpdatedAt$lambda$0(function1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Integer> selectWatching(int user_id) {
        void var1_1;
        return new SelectWatchingQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectWatching$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Integer> selectFollowedAnimeIds(int userId2) {
        void var1_1;
        Object[] objectArray = new ColumnAdapter[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = this.UserWatchingAdapter.getAnime_idAdapter();
        objectArray2[1] = this.UserWatchLaterAdapter.getAnime_idAdapter();
        if (!(SetsKt.setOf((Object[])objectArray2).size() == 1)) {
            String userId2 = "Adapter types are expected to be identical.";
            throw new IllegalStateException(userId2.toString());
        }
        return new SelectFollowedAnimeIdsQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectFollowedAnimeIds$lambda$1(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectWatchingForSync(int user_id, Function2<? super Integer, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectWatchingForSyncQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectWatchingForSync$lambda$0((Function2)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectWatchingForSync> selectWatchingForSync(int user_id) {
        void var1_1;
        Function2 function2 = selectWatchingForSync.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function2, (String)"mapper");
        return new SelectWatchingForSyncQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectWatchingForSync$lambda$0(function2, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> isWatching(int anime_id, int user_id) {
        void var2_2;
        void var1_1;
        return new IsWatchingQuery(this, (int)var1_1, (int)var2_2, UserDataQueries::isWatching$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> maxWatchingUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new MaxWatchingUpdatedAtQuery(this, (int)var1_1, arg_0 -> UserDataQueries.maxWatchingUpdatedAt$lambda$0((Function1)var2_2, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<MaxWatchingUpdatedAt> maxWatchingUpdatedAt(int user_id) {
        void var1_1;
        Function1 function1 = maxWatchingUpdatedAt.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        return new MaxWatchingUpdatedAtQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.maxWatchingUpdatedAt$lambda$0(function1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Integer> selectViews(int user_id) {
        void var1_1;
        return new SelectViewsQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectViews$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectViewsForSync(int user_id, Function2<? super Integer, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectViewsForSyncQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectViewsForSync$lambda$0((Function2)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectViewsForSync> selectViewsForSync(int user_id) {
        void var1_1;
        Function2 function2 = selectViewsForSync.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function2, (String)"mapper");
        return new SelectViewsForSyncQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectViewsForSync$lambda$0(function2, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> isView(int anime_id, int user_id) {
        void var2_2;
        void var1_1;
        return new IsViewQuery(this, (int)var1_1, (int)var2_2, UserDataQueries::isView$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> maxViewUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new MaxViewUpdatedAtQuery(this, (int)var1_1, arg_0 -> UserDataQueries.maxViewUpdatedAt$lambda$0((Function1)var2_2, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<MaxViewUpdatedAt> maxViewUpdatedAt(int user_id) {
        void var1_1;
        Function1 function1 = maxViewUpdatedAt.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        return new MaxViewUpdatedAtQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.maxViewUpdatedAt$lambda$0(function1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Integer> selectWatchLater(int user_id) {
        void var1_1;
        return new SelectWatchLaterQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectWatchLater$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectWatchLaterForSync(int user_id, Function2<? super Integer, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectWatchLaterForSyncQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectWatchLaterForSync$lambda$0((Function2)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectWatchLaterForSync> selectWatchLaterForSync(int user_id) {
        void var1_1;
        Function2 function2 = selectWatchLaterForSync.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function2, (String)"mapper");
        return new SelectWatchLaterForSyncQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectWatchLaterForSync$lambda$0(function2, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> isWatchLater(int anime_id, int user_id) {
        void var2_2;
        void var1_1;
        return new IsWatchLaterQuery(this, (int)var1_1, (int)var2_2, UserDataQueries::isWatchLater$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> maxWatchLaterUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new MaxWatchLaterUpdatedAtQuery(this, (int)var1_1, arg_0 -> UserDataQueries.maxWatchLaterUpdatedAt$lambda$0((Function1)var2_2, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<MaxWatchLaterUpdatedAt> maxWatchLaterUpdatedAt(int user_id) {
        void var1_1;
        Function1 function1 = maxWatchLaterUpdatedAt.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        return new MaxWatchLaterUpdatedAtQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.maxWatchLaterUpdatedAt$lambda$0(function1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectFavoritesWithAnime(int user_id, Function7<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Long, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectFavoritesWithAnimeQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectFavoritesWithAnime$lambda$0((Function7)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectFavoritesWithAnime> selectFavoritesWithAnime(int user_id) {
        void var1_1;
        Function7 function7 = selectFavoritesWithAnime.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function7, (String)"mapper");
        return new SelectFavoritesWithAnimeQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectFavoritesWithAnime$lambda$0(function7, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectWatchingWithAnime(int user_id, Function7<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Long, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectWatchingWithAnimeQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectWatchingWithAnime$lambda$0((Function7)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectWatchingWithAnime> selectWatchingWithAnime(int user_id) {
        void var1_1;
        Function7 function7 = selectWatchingWithAnime.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function7, (String)"mapper");
        return new SelectWatchingWithAnimeQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectWatchingWithAnime$lambda$0(function7, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectViewsWithAnime(int user_id, Function7<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Long, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectViewsWithAnimeQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectViewsWithAnime$lambda$0((Function7)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectViewsWithAnime> selectViewsWithAnime(int user_id) {
        void var1_1;
        Function7 function7 = selectViewsWithAnime.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function7, (String)"mapper");
        return new SelectViewsWithAnimeQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectViewsWithAnime$lambda$0(function7, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectWatchLaterWithAnime(int user_id, Function7<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Long, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectWatchLaterWithAnimeQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectWatchLaterWithAnime$lambda$0((Function7)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectWatchLaterWithAnime> selectWatchLaterWithAnime(int user_id) {
        void var1_1;
        Function7 function7 = selectWatchLaterWithAnime.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function7, (String)"mapper");
        return new SelectWatchLaterWithAnimeQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectWatchLaterWithAnime$lambda$0(function7, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectKeepWatchingWithAnime(int userId, Function11<? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super Boolean, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectKeepWatchingWithAnimeQuery(this, (int)var1_1, arg_0 -> UserDataQueries.selectKeepWatchingWithAnime$lambda$0((Function11)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectKeepWatchingWithAnime> selectKeepWatchingWithAnime(int userId) {
        void var1_1;
        Function11 function11 = selectKeepWatchingWithAnime.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function11, (String)"mapper");
        return new SelectKeepWatchingWithAnimeQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.selectKeepWatchingWithAnime$lambda$0(function11, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectProgressByEpisode(int episode_id, int user_id, Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super String, ? super Boolean, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectProgressByEpisodeQuery(this, (int)var1_1, (int)var2_2, arg_0 -> UserDataQueries.selectProgressByEpisode$lambda$0((Function8)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<WatchProgressEntity> selectProgressByEpisode(int episode_id, int user_id) {
        void var1_1;
        void var2_3;
        Function8 function8 = selectProgressByEpisode.2.INSTANCE;
        void var3_5 = var2_3;
        var2_3 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function8, (String)"mapper");
        return new SelectProgressByEpisodeQuery(userDataQueries, (int)var2_3, (int)var3_5, arg_0 -> UserDataQueries.selectProgressByEpisode$lambda$0(function8, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectProgressByAnime(int anime_id, int user_id, Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super String, ? super Boolean, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectProgressByAnimeQuery(this, (int)var1_1, (int)var2_2, arg_0 -> UserDataQueries.selectProgressByAnime$lambda$0((Function8)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<WatchProgressEntity> selectProgressByAnime(int anime_id, int user_id) {
        void var1_1;
        void var2_3;
        Function8 function8 = selectProgressByAnime.2.INSTANCE;
        void var3_5 = var2_3;
        var2_3 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function8, (String)"mapper");
        return new SelectProgressByAnimeQuery(userDataQueries, (int)var2_3, (int)var3_5, arg_0 -> UserDataQueries.selectProgressByAnime$lambda$0(function8, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> getLatestProgressForSync(int userId, Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super String, ? super Boolean, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new GetLatestProgressForSyncQuery(this, (int)var1_1, arg_0 -> UserDataQueries.getLatestProgressForSync$lambda$0((Function8)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<WatchProgressEntity> getLatestProgressForSync(int userId) {
        void var1_1;
        Function8 function8 = getLatestProgressForSync.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function8, (String)"mapper");
        return new GetLatestProgressForSyncQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.getLatestProgressForSync$lambda$0(function8, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Boolean> shouldAutoCompleteAnime(int episodeId, int userId, int animeId) {
        void var3_3;
        void var2_2;
        void var1_1;
        return new ShouldAutoCompleteAnimeQuery(this, (int)var1_1, (int)var2_2, (int)var3_3, UserDataQueries::shouldAutoCompleteAnime$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> maxProgressUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new MaxProgressUpdatedAtQuery(this, (int)var1_1, arg_0 -> UserDataQueries.maxProgressUpdatedAt$lambda$0((Function1)var2_2, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<MaxProgressUpdatedAt> maxProgressUpdatedAt(int user_id) {
        void var1_1;
        Function1 function1 = maxProgressUpdatedAt.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        return new MaxProgressUpdatedAtQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.maxProgressUpdatedAt$lambda$0(function1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Boolean> isEpisodeViewed(int episode_id, int user_id) {
        void var2_2;
        void var1_1;
        return new IsEpisodeViewedQuery(this, (int)var1_1, (int)var2_2, UserDataQueries::isEpisodeViewed$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Integer> selectViewedEpisodeIds(int anime_id, int user_id) {
        void var2_2;
        void var1_1;
        return new SelectViewedEpisodeIdsQuery(this, (int)var1_1, (int)var2_2, arg_0 -> UserDataQueries.selectViewedEpisodeIds$lambda$0(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectSearchedAnimes(long value, Function4<? super Integer, ? super String, ? super String, ? super String, ? extends T> mapper) {
        void var3_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectSearchedAnimesQuery(this, (long)var1_1, arg_0 -> UserDataQueries.selectSearchedAnimes$lambda$0((Function4)var3_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectSearchedAnimes> selectSearchedAnimes(long value_) {
        void var1_1;
        Function4 function4 = selectSearchedAnimes.2.INSTANCE;
        void var4_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function4, (String)"mapper");
        return new SelectSearchedAnimesQuery(userDataQueries, (long)var4_4, arg_0 -> UserDataQueries.selectSearchedAnimes$lambda$0(function4, userDataQueries, arg_0));
    }

    public final Query<Long> countGuestData() {
        String[] stringArray = new String[6];
        String[] stringArray2 = stringArray;
        stringArray[0] = "WatchProgressEntity";
        stringArray2[1] = "UserFavorite";
        stringArray2[2] = "UserWatching";
        stringArray2[3] = "UserView";
        stringArray2[4] = "UserWatchLater";
        stringArray2[5] = "ViewedEpisodeEntity";
        return QueryKt.Query((int)1485148266, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"UserData.sq", (String)"countGuestData", (String)"SELECT (\n    (SELECT COUNT(*) FROM WatchProgressEntity WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM UserFavorite WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM UserWatching WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM UserView WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM UserWatchLater WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM ViewedEpisodeEntity WHERE user_id = 0)\n)", UserDataQueries::countGuestData$lambda$0);
    }

    public final Query<Long> countGuestFavorites() {
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "UserFavorite";
        return QueryKt.Query((int)1376207255, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"UserData.sq", (String)"countGuestFavorites", (String)"SELECT COUNT(*) FROM UserFavorite WHERE user_id = 0", UserDataQueries::countGuestFavorites$lambda$0);
    }

    public final Query<Long> countGuestWatching() {
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "UserWatching";
        return QueryKt.Query((int)924233075, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"UserData.sq", (String)"countGuestWatching", (String)"SELECT COUNT(*) FROM UserWatching WHERE user_id = 0", UserDataQueries::countGuestWatching$lambda$0);
    }

    public final Query<Long> countGuestViews() {
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "UserView";
        return QueryKt.Query((int)-1188195922, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"UserData.sq", (String)"countGuestViews", (String)"SELECT COUNT(*) FROM UserView WHERE user_id = 0", UserDataQueries::countGuestViews$lambda$0);
    }

    public final Query<Long> countGuestWatchLater() {
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "UserWatchLater";
        return QueryKt.Query((int)-897398851, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"UserData.sq", (String)"countGuestWatchLater", (String)"SELECT COUNT(*) FROM UserWatchLater WHERE user_id = 0", UserDataQueries::countGuestWatchLater$lambda$0);
    }

    public final Query<Long> countGuestProgress() {
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "WatchProgressEntity";
        return QueryKt.Query((int)-622001427, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"UserData.sq", (String)"countGuestProgress", (String)"SELECT COUNT(*) FROM WatchProgressEntity WHERE user_id = 0", UserDataQueries::countGuestProgress$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> getAllProgress(int user_id, Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super String, ? super Boolean, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new GetAllProgressQuery(this, (int)var1_1, arg_0 -> UserDataQueries.getAllProgress$lambda$0((Function8)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<WatchProgressEntity> getAllProgress(int user_id) {
        void var1_1;
        Function8 function8 = getAllProgress.2.INSTANCE;
        void var2_4 = var1_1;
        UserDataQueries userDataQueries = this;
        Intrinsics.checkNotNullParameter((Object)function8, (String)"mapper");
        return new GetAllProgressQuery(userDataQueries, (int)var2_4, arg_0 -> UserDataQueries.getAllProgress$lambda$0(function8, userDataQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> insertFavorite(int anime_id, int user_id, String updated_at) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1338424692), "INSERT OR REPLACE INTO UserFavorite(anime_id, user_id, updated_at) VALUES (?, ?, ?)", 3, arg_0 -> UserDataQueries.insertFavorite$lambda$0(this, anime_id, (int)var2_3, (String)var3_4, arg_0));
        this.notifyQueries(-1338424692, UserDataQueries::insertFavorite$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteFavorite(int anime_id, int user_id) {
        void var1_2;
        void var2_3;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-419564674), "DELETE FROM UserFavorite WHERE anime_id = ? AND user_id = ?", 2, arg_0 -> UserDataQueries.deleteFavorite$lambda$0(this, anime_id, (int)var2_3, arg_0));
        this.notifyQueries(-419564674, UserDataQueries::deleteFavorite$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteAllFavoritesForUser(int user_id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1133699460), "DELETE FROM UserFavorite WHERE user_id = ?", 1, arg_0 -> UserDataQueries.deleteAllFavoritesForUser$lambda$0(this, user_id, arg_0));
        this.notifyQueries(-1133699460, UserDataQueries::deleteAllFavoritesForUser$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> insertWatching(int anime_id, int user_id, String updated_at) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1844058717), "INSERT OR REPLACE INTO UserWatching(anime_id, user_id, updated_at) VALUES (?, ?, ?)", 3, arg_0 -> UserDataQueries.insertWatching$lambda$0(this, anime_id, (int)var2_3, (String)var3_4, arg_0));
        this.notifyQueries(-1844058717, UserDataQueries::insertWatching$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteWatching(int anime_id, int user_id) {
        void var1_2;
        void var2_3;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-925198699), "DELETE FROM UserWatching WHERE anime_id = ? AND user_id = ?", 2, arg_0 -> UserDataQueries.deleteWatching$lambda$0(this, anime_id, (int)var2_3, arg_0));
        this.notifyQueries(-925198699, UserDataQueries::deleteWatching$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteAllWatchingForUser(int user_id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(987679618), "DELETE FROM UserWatching WHERE user_id = ?", 1, arg_0 -> UserDataQueries.deleteAllWatchingForUser$lambda$0(this, user_id, arg_0));
        this.notifyQueries(987679618, UserDataQueries::deleteAllWatchingForUser$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> insertView(int anime_id, int user_id, String updated_at) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(785427349), "INSERT OR REPLACE INTO UserView(anime_id, user_id, updated_at) VALUES (?, ?, ?)", 3, arg_0 -> UserDataQueries.insertView$lambda$0(this, anime_id, (int)var2_3, (String)var3_4, arg_0));
        this.notifyQueries(785427349, UserDataQueries::insertView$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteView(int anime_id, int user_id) {
        void var1_2;
        void var2_3;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1583850887), "DELETE FROM UserView WHERE anime_id = ? AND user_id = ?", 2, arg_0 -> UserDataQueries.deleteView$lambda$0(this, anime_id, (int)var2_3, arg_0));
        this.notifyQueries(1583850887, UserDataQueries::deleteView$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteAllViewsForUser(int user_id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(189832709), "DELETE FROM UserView WHERE user_id = ?", 1, arg_0 -> UserDataQueries.deleteAllViewsForUser$lambda$0(this, user_id, arg_0));
        this.notifyQueries(189832709, UserDataQueries::deleteAllViewsForUser$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> insertWatchLater(int anime_id, int user_id, String updated_at) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1653912557), "INSERT OR REPLACE INTO UserWatchLater(anime_id, user_id, updated_at) VALUES (?, ?, ?)", 3, arg_0 -> UserDataQueries.insertWatchLater$lambda$0(this, anime_id, (int)var2_3, (String)var3_4, arg_0));
        this.notifyQueries(1653912557, UserDataQueries::insertWatchLater$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteWatchLater(int anime_id, int user_id) {
        void var1_2;
        void var2_3;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-84873121), "DELETE FROM UserWatchLater WHERE anime_id = ? AND user_id = ?", 2, arg_0 -> UserDataQueries.deleteWatchLater$lambda$0(this, anime_id, (int)var2_3, arg_0));
        this.notifyQueries(-84873121, UserDataQueries::deleteWatchLater$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteAllWatchLaterForUser(int user_id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(939220408), "DELETE FROM UserWatchLater WHERE user_id = ?", 1, arg_0 -> UserDataQueries.deleteAllWatchLaterForUser$lambda$0(this, user_id, arg_0));
        this.notifyQueries(939220408, UserDataQueries::deleteAllWatchLaterForUser$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteAnimeProgressBefore(int animeId, int userId, String deletedAt) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)deletedAt, (String)"deletedAt");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(845446782), "DELETE FROM WatchProgressEntity WHERE anime_id = ? AND user_id = ?\nAND COALESCE(julianday(updated_at), 0) <= julianday(?)", 3, arg_0 -> UserDataQueries.deleteAnimeProgressBefore$lambda$0(this, animeId, (int)var2_3, (String)var3_4, arg_0));
        this.notifyQueries(845446782, UserDataQueries::deleteAnimeProgressBefore$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> upsertProgress(int episode_id, int user_id, int anime_id, int episode_number, long position_ms, long duration_ms, boolean completed, String updated_at) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1453868141), "INSERT OR REPLACE INTO WatchProgressEntity(\n    episode_id, user_id, anime_id, episode_number, position_ms, duration_ms, completed, updated_at\n)\nVALUES (?, ?, ?, ?, ?, ?, ?, ?)", 8, arg_0 -> UserDataQueries.upsertProgress$lambda$0(this, episode_id, (int)var2_3, (int)var3_4, episode_number, position_ms, duration_ms, completed, updated_at, arg_0));
        this.notifyQueries(-1453868141, UserDataQueries::upsertProgress$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteProgressByEpisode(int episode_id, int user_id) {
        void var1_2;
        void var2_3;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(941842005), "DELETE FROM WatchProgressEntity WHERE episode_id = ? AND user_id = ?", 2, arg_0 -> UserDataQueries.deleteProgressByEpisode$lambda$0(this, episode_id, (int)var2_3, arg_0));
        this.notifyQueries(941842005, UserDataQueries::deleteProgressByEpisode$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteProgressByAnime(int anime_id, int user_id) {
        void var1_2;
        void var2_3;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(243035982), "DELETE FROM WatchProgressEntity WHERE anime_id = ? AND user_id = ?", 2, arg_0 -> UserDataQueries.deleteProgressByAnime$lambda$0(this, anime_id, (int)var2_3, arg_0));
        this.notifyQueries(243035982, UserDataQueries::deleteProgressByAnime$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    private QueryResult<Long> deleteAllProgressForUser(int user_id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-8505144), "DELETE FROM WatchProgressEntity WHERE user_id = ?", 1, arg_0 -> UserDataQueries.deleteAllProgressForUser$lambda$0(this, user_id, arg_0));
        this.notifyQueries(-8505144, UserDataQueries::deleteAllProgressForUser$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> markEpisodeViewed(int episode_id, int user_id, int anime_id, String viewed_at) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)viewed_at, (String)"viewed_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1046154139), "INSERT OR REPLACE INTO ViewedEpisodeEntity(episode_id, user_id, anime_id, viewed_at) VALUES (?, ?, ?, ?)", 4, arg_0 -> UserDataQueries.markEpisodeViewed$lambda$0(this, episode_id, (int)var2_3, (int)var3_4, viewed_at, arg_0));
        this.notifyQueries(1046154139, UserDataQueries::markEpisodeViewed$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> unmarkEpisodeViewed(int episode_id, int user_id) {
        void var1_2;
        void var2_3;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(942711778), "DELETE FROM ViewedEpisodeEntity WHERE episode_id = ? AND user_id = ?", 2, arg_0 -> UserDataQueries.unmarkEpisodeViewed$lambda$0(this, episode_id, (int)var2_3, arg_0));
        this.notifyQueries(942711778, UserDataQueries::unmarkEpisodeViewed$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> insertSearchedAnime(Integer anime_id, String visited_at) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)visited_at, (String)"visited_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-866150019), "INSERT OR REPLACE INTO SearchedAnimeEntity(anime_id, visited_at) VALUES (?, ?)", 2, arg_0 -> UserDataQueries.insertSearchedAnime$lambda$0(anime_id, (String)var2_2, this, arg_0));
        this.notifyQueries(-866150019, UserDataQueries::insertSearchedAnime$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteSearchedAnime(int anime_id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(570273739), "DELETE FROM SearchedAnimeEntity WHERE anime_id = ?", 1, arg_0 -> UserDataQueries.deleteSearchedAnime$lambda$0(this, anime_id, arg_0));
        this.notifyQueries(570273739, UserDataQueries::deleteSearchedAnime$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> clearSearchedAnimes() {
        void var1_1;
        QueryResult result2 = SqlDriver.DefaultImpls.execute$default((SqlDriver)this.getDriver(), (Integer)-588135268, (String)"DELETE FROM SearchedAnimeEntity", (int)0, null, (int)8, null);
        this.notifyQueries(-588135268, UserDataQueries::clearSearchedAnimes$lambda$0);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> trimSearchedAnimes() {
        void var1_1;
        QueryResult result2 = SqlDriver.DefaultImpls.execute$default((SqlDriver)this.getDriver(), (Integer)-732060161, (String)"DELETE FROM SearchedAnimeEntity WHERE anime_id NOT IN (\n    SELECT anime_id FROM SearchedAnimeEntity ORDER BY visited_at DESC LIMIT 30\n)", (int)0, null, (int)8, null);
        this.notifyQueries(-732060161, UserDataQueries::trimSearchedAnimes$lambda$0);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private QueryResult<Long> deleteGuestConflictsProgress(int user_id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-26495080), "DELETE FROM WatchProgressEntity WHERE user_id = 0\n    AND episode_id IN (SELECT episode_id FROM WatchProgressEntity WHERE user_id = ?)", 1, arg_0 -> UserDataQueries.deleteGuestConflictsProgress$lambda$0(this, user_id, arg_0));
        this.notifyQueries(-26495080, UserDataQueries::deleteGuestConflictsProgress$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> migrateFavorites(int user_id, String updated_at) {
        void var1_2;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(692229699), "INSERT OR IGNORE INTO UserFavorite (anime_id, user_id, updated_at)\nSELECT anime_id, ?, ? FROM UserFavorite WHERE user_id = 0", 2, arg_0 -> UserDataQueries.migrateFavorites$lambda$0(this, user_id, (String)var2_3, arg_0));
        this.notifyQueries(692229699, UserDataQueries::migrateFavorites$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> migrateWatching(int user_id, String updated_at) {
        void var1_2;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1040716615), "INSERT OR IGNORE INTO UserWatching (anime_id, user_id, updated_at)\nSELECT anime_id, ?, ? FROM UserWatching WHERE user_id = 0", 2, arg_0 -> UserDataQueries.migrateWatching$lambda$0(this, user_id, (String)var2_3, arg_0));
        this.notifyQueries(1040716615, UserDataQueries::migrateWatching$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> migrateViews(int user_id, String updated_at) {
        void var1_2;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(977673306), "INSERT OR IGNORE INTO UserView (anime_id, user_id, updated_at)\nSELECT anime_id, ?, ? FROM UserView WHERE user_id = 0", 2, arg_0 -> UserDataQueries.migrateViews$lambda$0(this, user_id, (String)var2_3, arg_0));
        this.notifyQueries(977673306, UserDataQueries::migrateViews$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> migrateWatchLater(int user_id, String updated_at) {
        void var1_2;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-625866607), "INSERT OR IGNORE INTO UserWatchLater (anime_id, user_id, updated_at)\nSELECT anime_id, ?, ? FROM UserWatchLater WHERE user_id = 0", 2, arg_0 -> UserDataQueries.migrateWatchLater$lambda$0(this, user_id, (String)var2_3, arg_0));
        this.notifyQueries(-625866607, UserDataQueries::migrateWatchLater$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> migrateProgress(int user_id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-505517887), "INSERT OR IGNORE INTO WatchProgressEntity (\n    episode_id, user_id, anime_id, episode_number, position_ms, duration_ms, completed, updated_at\n)\nSELECT episode_id, ?, anime_id, episode_number, position_ms, duration_ms, completed, updated_at\nFROM WatchProgressEntity WHERE user_id = 0", 1, arg_0 -> UserDataQueries.migrateProgress$lambda$0(this, user_id, arg_0));
        this.notifyQueries(-505517887, UserDataQueries::migrateProgress$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> migrateViewedEpisodes(int user_id, String viewed_at) {
        void var1_2;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)viewed_at, (String)"viewed_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1266858896), "INSERT OR IGNORE INTO ViewedEpisodeEntity (episode_id, user_id, anime_id, viewed_at)\nSELECT episode_id, ?, anime_id, ? FROM ViewedEpisodeEntity WHERE user_id = 0", 2, arg_0 -> UserDataQueries.migrateViewedEpisodes$lambda$0(this, user_id, (String)var2_3, arg_0));
        this.notifyQueries(1266858896, UserDataQueries::migrateViewedEpisodes$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteGuestFavorite() {
        void var1_1;
        QueryResult result2 = SqlDriver.DefaultImpls.execute$default((SqlDriver)this.getDriver(), (Integer)287028978, (String)"DELETE FROM UserFavorite WHERE user_id = 0", (int)0, null, (int)8, null);
        this.notifyQueries(287028978, UserDataQueries::deleteGuestFavorite$lambda$0);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteGuestWatching() {
        void var1_1;
        QueryResult result2 = SqlDriver.DefaultImpls.execute$default((SqlDriver)this.getDriver(), (Integer)-218605047, (String)"DELETE FROM UserWatching WHERE user_id = 0", (int)0, null, (int)8, null);
        this.notifyQueries(-218605047, UserDataQueries::deleteGuestWatching$lambda$0);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteGuestView() {
        void var1_1;
        QueryResult result2 = SqlDriver.DefaultImpls.execute$default((SqlDriver)this.getDriver(), (Integer)775504635, (String)"DELETE FROM UserView WHERE user_id = 0", (int)0, null, (int)8, null);
        this.notifyQueries(775504635, UserDataQueries::deleteGuestView$lambda$0);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteGuestWatchLater() {
        void var1_1;
        QueryResult result2 = SqlDriver.DefaultImpls.execute$default((SqlDriver)this.getDriver(), (Integer)346793683, (String)"DELETE FROM UserWatchLater WHERE user_id = 0", (int)0, null, (int)8, null);
        this.notifyQueries(346793683, UserDataQueries::deleteGuestWatchLater$lambda$0);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteGuestProgress() {
        void var1_1;
        QueryResult result2 = SqlDriver.DefaultImpls.execute$default((SqlDriver)this.getDriver(), (Integer)-1764839549, (String)"DELETE FROM WatchProgressEntity WHERE user_id = 0", (int)0, null, (int)8, null);
        this.notifyQueries(-1764839549, UserDataQueries::deleteGuestProgress$lambda$0);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteGuestViewed() {
        void var1_1;
        QueryResult result2 = SqlDriver.DefaultImpls.execute$default((SqlDriver)this.getDriver(), (Integer)-2064352038, (String)"DELETE FROM ViewedEpisodeEntity WHERE user_id = 0", (int)0, null, (int)8, null);
        this.notifyQueries(-2064352038, UserDataQueries::deleteGuestViewed$lambda$0);
        return var1_1;
    }

    private static final long hasAnyLocalLists$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final int selectFavorites$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = userDataQueries.UserFavoriteAdapter.getAnime_idAdapter();
        Long l = var1_1.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return ((Number)columnAdapter.decode((Object)l)).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectFavoritesForSync$lambda$0(Function2 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function2 function2;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.UserFavoriteAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = var2_2.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        return function2.invoke(object, (Object)string2);
    }

    private static final long isFavorite$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object maxFavoriteUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return function1.invoke((Object)var1_1.getString(0));
    }

    /*
     * WARNING - void declaration
     */
    private static final int selectWatching$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = userDataQueries.UserWatchingAdapter.getAnime_idAdapter();
        Long l = var1_1.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return ((Number)columnAdapter.decode((Object)l)).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final int selectFollowedAnimeIds$lambda$1(UserDataQueries this$0, SqlCursor cursor) {
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = userDataQueries.UserWatchingAdapter.getAnime_idAdapter();
        Long l = var1_1.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return ((Number)columnAdapter.decode((Object)l)).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectWatchingForSync$lambda$0(Function2 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function2 function2;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.UserWatchingAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = var2_2.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        return function2.invoke(object, (Object)string2);
    }

    private static final long isWatching$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object maxWatchingUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return function1.invoke((Object)var1_1.getString(0));
    }

    /*
     * WARNING - void declaration
     */
    private static final int selectViews$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = userDataQueries.UserViewAdapter.getAnime_idAdapter();
        Long l = var1_1.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return ((Number)columnAdapter.decode((Object)l)).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectViewsForSync$lambda$0(Function2 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function2 function2;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.UserViewAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = var2_2.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        return function2.invoke(object, (Object)string2);
    }

    private static final long isView$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object maxViewUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return function1.invoke((Object)var1_1.getString(0));
    }

    /*
     * WARNING - void declaration
     */
    private static final int selectWatchLater$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = userDataQueries.UserWatchLaterAdapter.getAnime_idAdapter();
        Long l = var1_1.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return ((Number)columnAdapter.decode((Object)l)).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectWatchLaterForSync$lambda$0(Function2 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function2 function2;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.UserWatchLaterAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = var2_2.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        return function2.invoke(object, (Object)string2);
    }

    private static final long isWatchLater$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object maxWatchLaterUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return function1.invoke((Object)var1_1.getString(0));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectFavoritesWithAnime$lambda$0(Function7 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function7 function7;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.UserFavoriteAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        String string4 = cursor.getString(3);
        String string5 = cursor.getString(4);
        Intrinsics.checkNotNull((Object)string5);
        String string6 = cursor.getString(5);
        Intrinsics.checkNotNull((Object)string6);
        Long l2 = var2_2.getLong(6);
        Intrinsics.checkNotNull((Object)l2);
        return function7.invoke(object, (Object)string2, (Object)string3, (Object)string4, (Object)string5, (Object)string6, (Object)l2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectWatchingWithAnime$lambda$0(Function7 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function7 function7;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.UserWatchingAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        String string4 = cursor.getString(3);
        String string5 = cursor.getString(4);
        Intrinsics.checkNotNull((Object)string5);
        String string6 = cursor.getString(5);
        Intrinsics.checkNotNull((Object)string6);
        Long l2 = var2_2.getLong(6);
        Intrinsics.checkNotNull((Object)l2);
        return function7.invoke(object, (Object)string2, (Object)string3, (Object)string4, (Object)string5, (Object)string6, (Object)l2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectViewsWithAnime$lambda$0(Function7 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function7 function7;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.UserViewAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        String string4 = cursor.getString(3);
        String string5 = cursor.getString(4);
        Intrinsics.checkNotNull((Object)string5);
        String string6 = cursor.getString(5);
        Intrinsics.checkNotNull((Object)string6);
        Long l2 = var2_2.getLong(6);
        Intrinsics.checkNotNull((Object)l2);
        return function7.invoke(object, (Object)string2, (Object)string3, (Object)string4, (Object)string5, (Object)string6, (Object)l2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectWatchLaterWithAnime$lambda$0(Function7 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function7 function7;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.UserWatchLaterAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        String string4 = cursor.getString(3);
        String string5 = cursor.getString(4);
        Intrinsics.checkNotNull((Object)string5);
        String string6 = cursor.getString(5);
        Intrinsics.checkNotNull((Object)string6);
        Long l2 = var2_2.getLong(6);
        Intrinsics.checkNotNull((Object)l2);
        return function7.invoke(object, (Object)string2, (Object)string3, (Object)string4, (Object)string5, (Object)string6, (Object)l2);
    }

    private static final Object selectKeepWatchingWithAnime$lambda$0(Function11 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Integer n;
        Object object;
        Function11 function11;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Function11 function112 = function11;
        ColumnAdapter<Integer, Long> columnAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object2 = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object3 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object4 = columnAdapter3.decode((Object)l3);
        Long l4 = cursor.getLong(3);
        Long l5 = l4;
        Intrinsics.checkNotNull((Object)l4);
        Long l6 = cursor.getLong(4);
        Long l7 = l6;
        Intrinsics.checkNotNull((Object)l6);
        Boolean bl = cursor.getBoolean(5);
        Boolean bl2 = bl;
        Intrinsics.checkNotNull((Object)bl);
        String string2 = cursor.getString(6);
        String string3 = string2;
        Intrinsics.checkNotNull((Object)string2);
        String string4 = cursor.getString(7);
        String string5 = string4;
        Intrinsics.checkNotNull((Object)string4);
        String string6 = cursor.getString(8);
        String string7 = cursor.getString(9);
        Long l8 = object.getLong(10);
        if (l8 != null) {
            Integer n2;
            long l9 = ((Number)l8).longValue();
            String string8 = string7;
            String string9 = string6;
            String string10 = string5;
            String string11 = string3;
            Boolean bl3 = bl2;
            Long l10 = l7;
            Long l11 = l5;
            Object object5 = object4;
            Object object6 = object3;
            object = object2;
            function11 = function112;
            n2 = ((Number)((UserDataQueries)((Object)n2)).EpisodeEntityAdapter.getNumberAdapter().decode((Object)l9)).intValue();
            function112 = function11;
            object2 = object;
            object3 = object6;
            object4 = object5;
            l5 = l11;
            l7 = l10;
            bl2 = bl3;
            string3 = string11;
            string5 = string10;
            string6 = string9;
            string7 = string8;
            n = n2;
        } else {
            n = null;
        }
        return function112.invoke(object2, object3, object4, (Object)l5, (Object)l7, (Object)bl2, (Object)string3, (Object)string5, (Object)string6, (Object)string7, n);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectProgressByEpisode$lambda$0(Function8 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function8 function8;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.WatchProgressEntityAdapter.getUser_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = var1_1.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l6);
        String string2 = cursor.getString(6);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = var2_2.getBoolean(7);
        Intrinsics.checkNotNull((Object)bl);
        return function8.invoke(object, object2, object3, object4, (Object)l5, (Object)l6, (Object)string2, (Object)bl);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectProgressByAnime$lambda$0(Function8 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function8 function8;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.WatchProgressEntityAdapter.getUser_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = var1_1.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l6);
        String string2 = cursor.getString(6);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = var2_2.getBoolean(7);
        Intrinsics.checkNotNull((Object)bl);
        return function8.invoke(object, object2, object3, object4, (Object)l5, (Object)l6, (Object)string2, (Object)bl);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object getLatestProgressForSync$lambda$0(Function8 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function8 function8;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.WatchProgressEntityAdapter.getUser_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = var1_1.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l6);
        String string2 = cursor.getString(6);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = var2_2.getBoolean(7);
        Intrinsics.checkNotNull((Object)bl);
        return function8.invoke(object, object2, object3, object4, (Object)l5, (Object)l6, (Object)string2, (Object)bl);
    }

    private static final boolean shouldAutoCompleteAnime$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Boolean bl = sqlCursor.getBoolean(0);
        Intrinsics.checkNotNull((Object)bl);
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object maxProgressUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return function1.invoke((Object)var1_1.getString(0));
    }

    private static final boolean isEpisodeViewed$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Boolean bl = sqlCursor.getBoolean(0);
        Intrinsics.checkNotNull((Object)bl);
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private static final int selectViewedEpisodeIds$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = userDataQueries.ViewedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l = var1_1.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return ((Number)columnAdapter.decode((Object)l)).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectSearchedAnimes$lambda$0(Function4 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        void var2_2;
        Function4 function4;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.SearchedAnimeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull((Object)string2);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        return function4.invoke(object, (Object)string2, (Object)string3, (Object)var2_2.getString(3));
    }

    private static final long countGuestData$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    private static final long countGuestFavorites$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    private static final long countGuestWatching$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    private static final long countGuestViews$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    private static final long countGuestWatchLater$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    private static final long countGuestProgress$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object getAllProgress$lambda$0(Function8 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Function8 function8;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.WatchProgressEntityAdapter.getUser_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = var1_1.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l6);
        String string2 = cursor.getString(6);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = var2_2.getBoolean(7);
        Intrinsics.checkNotNull((Object)bl);
        return function8.invoke(object, object2, object3, object4, (Object)l5, (Object)l6, (Object)string2, (Object)bl);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit insertFavorite$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var3_3;
        void var2_2;
        UserDataQueries userDataQueries;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.UserFavoriteAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindString(2, (String)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit insertFavorite$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserFavorite");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteFavorite$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        void var2_2;
        UserDataQueries userDataQueries;
        void var3_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.UserFavoriteAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindLong(1, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteFavorite$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserFavorite");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteAllFavoritesForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        void var1_1;
        UserDataQueries userDataQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllFavoritesForUser$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserFavorite");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit insertWatching$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var3_3;
        void var2_2;
        UserDataQueries userDataQueries;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.UserWatchingAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindString(2, (String)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit insertWatching$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatching");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteWatching$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        void var2_2;
        UserDataQueries userDataQueries;
        void var3_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.UserWatchingAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindLong(1, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteWatching$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatching");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteAllWatchingForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        void var1_1;
        UserDataQueries userDataQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllWatchingForUser$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatching");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit insertView$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var3_3;
        void var2_2;
        UserDataQueries userDataQueries;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.UserViewAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindString(2, (String)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit insertView$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserView");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteView$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        void var2_2;
        UserDataQueries userDataQueries;
        void var3_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.UserViewAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindLong(1, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteView$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserView");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteAllViewsForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        void var1_1;
        UserDataQueries userDataQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllViewsForUser$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserView");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit insertWatchLater$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var3_3;
        void var2_2;
        UserDataQueries userDataQueries;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.UserWatchLaterAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindString(2, (String)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit insertWatchLater$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatchLater");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteWatchLater$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        void var2_2;
        UserDataQueries userDataQueries;
        void var3_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.UserWatchLaterAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindLong(1, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteWatchLater$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatchLater");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteAllWatchLaterForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        void var1_1;
        UserDataQueries userDataQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllWatchLaterForUser$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatchLater");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteAnimeProgressBefore$lambda$0(UserDataQueries this$0, int $animeId, int $userId, String $deletedAt, SqlPreparedStatement $this$execute) {
        void var3_3;
        void var2_2;
        UserDataQueries userDataQueries;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.WatchProgressEntityAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindString(2, (String)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit deleteAnimeProgressBefore$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"WatchProgressEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsertProgress$lambda$0(UserDataQueries this$0, int $episode_id, int $user_id, int $anime_id, int $episode_number, long $position_ms, long $duration_ms, boolean $completed, String $updated_at, SqlPreparedStatement $this$execute) {
        UserDataQueries userDataQueries;
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.WatchProgressEntityAdapter.getEpisode_idAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindLong(2, (Long)this$0.WatchProgressEntityAdapter.getAnime_idAdapter().encode((Object)((int)var3_3)));
        $this$execute.bindLong(3, (Long)userDataQueries.WatchProgressEntityAdapter.getEpisode_numberAdapter().encode((Object)$episode_number));
        $this$execute.bindLong(4, Long.valueOf($position_ms));
        $this$execute.bindLong(5, Long.valueOf($duration_ms));
        $this$execute.bindBoolean(6, Boolean.valueOf($completed));
        $this$execute.bindString(7, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit upsertProgress$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"WatchProgressEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteProgressByEpisode$lambda$0(UserDataQueries this$0, int $episode_id, int $user_id, SqlPreparedStatement $this$execute) {
        void var2_2;
        UserDataQueries userDataQueries;
        void var3_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.WatchProgressEntityAdapter.getEpisode_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindLong(1, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteProgressByEpisode$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"WatchProgressEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteProgressByAnime$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        void var2_2;
        UserDataQueries userDataQueries;
        void var3_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.WatchProgressEntityAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindLong(1, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteProgressByAnime$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"WatchProgressEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteAllProgressForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        void var1_1;
        UserDataQueries userDataQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllProgressForUser$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"WatchProgressEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit markEpisodeViewed$lambda$0(UserDataQueries this$0, int $episode_id, int $user_id, int $anime_id, String $viewed_at, SqlPreparedStatement $this$execute) {
        void var3_3;
        UserDataQueries userDataQueries;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.ViewedEpisodeEntityAdapter.getEpisode_idAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)this$0.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindLong(2, (Long)userDataQueries.ViewedEpisodeEntityAdapter.getAnime_idAdapter().encode((Object)((int)var3_3)));
        $this$execute.bindString(3, $viewed_at);
        return Unit.INSTANCE;
    }

    private static final Unit markEpisodeViewed$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"ViewedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit unmarkEpisodeViewed$lambda$0(UserDataQueries this$0, int $episode_id, int $user_id, SqlPreparedStatement $this$execute) {
        void var2_2;
        UserDataQueries userDataQueries;
        void var3_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.ViewedEpisodeEntityAdapter.getEpisode_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindLong(1, (Long)userDataQueries.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode((Object)((int)var2_2)));
        return Unit.INSTANCE;
    }

    private static final Unit unmarkEpisodeViewed$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"ViewedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit insertSearchedAnime$lambda$0(Integer $anime_id2, String $visited_at, UserDataQueries this$0, SqlPreparedStatement $this$execute) {
        void var1_3;
        void var3_5;
        Long l;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        SqlPreparedStatement sqlPreparedStatement = $this$execute;
        int n = 0;
        Integer n2 = $anime_id2;
        if (n2 != null) {
            void var0_1;
            void var2_4;
            int $anime_id2 = ((Number)n2).intValue();
            SqlPreparedStatement sqlPreparedStatement2 = sqlPreparedStatement;
            Long l2 = ((Number)var2_4.SearchedAnimeEntityAdapter.getAnime_idAdapter().encode((Object)((int)var0_1))).longValue();
            sqlPreparedStatement = sqlPreparedStatement2;
            n = 0;
            l = l2;
        } else {
            l = null;
        }
        sqlPreparedStatement.bindLong(n, l);
        var3_5.bindString(1, (String)var1_3);
        return Unit.INSTANCE;
    }

    private static final Unit insertSearchedAnime$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"SearchedAnimeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteSearchedAnime$lambda$0(UserDataQueries this$0, int $anime_id, SqlPreparedStatement $this$execute) {
        void var1_1;
        UserDataQueries userDataQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)userDataQueries.SearchedAnimeEntityAdapter.getAnime_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteSearchedAnime$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"SearchedAnimeEntity");
        return Unit.INSTANCE;
    }

    private static final Unit clearSearchedAnimes$lambda$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"SearchedAnimeEntity");
        return Unit.INSTANCE;
    }

    private static final Unit trimSearchedAnimes$lambda$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"SearchedAnimeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteGuestConflictsProgress$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        void var1_1;
        UserDataQueries userDataQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteGuestConflictsProgress$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"WatchProgressEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit migrateFavorites$lambda$0(UserDataQueries this$0, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var2_2;
        void var3_3;
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindString(1, (String)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit migrateFavorites$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserFavorite");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit migrateWatching$lambda$0(UserDataQueries this$0, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var2_2;
        void var3_3;
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindString(1, (String)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit migrateWatching$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatching");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit migrateViews$lambda$0(UserDataQueries this$0, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var2_2;
        void var3_3;
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindString(1, (String)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit migrateViews$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserView");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit migrateWatchLater$lambda$0(UserDataQueries this$0, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        void var2_2;
        void var3_3;
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindString(1, (String)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit migrateWatchLater$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatchLater");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit migrateProgress$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        void var1_1;
        UserDataQueries userDataQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit migrateProgress$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"WatchProgressEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit migrateViewedEpisodes$lambda$0(UserDataQueries this$0, int $user_id, String $viewed_at, SqlPreparedStatement $this$execute) {
        void var2_2;
        void var3_3;
        void var1_1;
        UserDataQueries userDataQueries;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)userDataQueries.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode((Object)((int)var1_1)));
        var3_3.bindString(1, (String)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit migrateViewedEpisodes$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"ViewedEpisodeEntity");
        return Unit.INSTANCE;
    }

    private static final Unit deleteGuestFavorite$lambda$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserFavorite");
        return Unit.INSTANCE;
    }

    private static final Unit deleteGuestWatching$lambda$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatching");
        return Unit.INSTANCE;
    }

    private static final Unit deleteGuestView$lambda$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserView");
        return Unit.INSTANCE;
    }

    private static final Unit deleteGuestWatchLater$lambda$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"UserWatchLater");
        return Unit.INSTANCE;
    }

    private static final Unit deleteGuestProgress$lambda$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"WatchProgressEntity");
        return Unit.INSTANCE;
    }

    private static final Unit deleteGuestViewed$lambda$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"ViewedEpisodeEntity");
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$GetAllProgressQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class GetAllProgressQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public GetAllProgressQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "WatchProgressEntity";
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
            stringArray[0] = "WatchProgressEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-884879153), "SELECT WatchProgressEntity.episode_id, WatchProgressEntity.user_id, WatchProgressEntity.anime_id, WatchProgressEntity.episode_number, WatchProgressEntity.position_ms, WatchProgressEntity.duration_ms, WatchProgressEntity.updated_at, WatchProgressEntity.completed FROM WatchProgressEntity WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> GetAllProgressQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:getAllProgress";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, GetAllProgressQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$GetLatestProgressForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "userId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class GetLatestProgressForSyncQuery<T>
    extends Query<T> {
        private final int userId;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public GetLatestProgressForSyncQuery(UserDataQueries this$0, int userId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.userId = var2_2;
        }

        private int getUserId() {
            return this.userId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "WatchProgressEntity";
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
            stringArray[0] = "WatchProgressEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1368355279), "WITH latest_time AS (\n    SELECT anime_id, MAX(COALESCE(julianday(updated_at), 0)) AS newest\n    FROM WatchProgressEntity\n    WHERE user_id = ?\n    GROUP BY anime_id\n),\nlatest_rows AS (\n    SELECT w.anime_id, MAX(w.rowid) AS row_id\n    FROM WatchProgressEntity w\n    INNER JOIN latest_time t ON t.anime_id = w.anime_id\n        AND COALESCE(julianday(w.updated_at), 0) = t.newest\n    WHERE w.user_id = ?\n    GROUP BY w.anime_id\n)\nSELECT w.episode_id, w.user_id, w.anime_id, w.episode_number, w.position_ms, w.duration_ms, w.updated_at, w.completed FROM WatchProgressEntity w\nWHERE w.user_id = ?\nAND w.rowid IN (SELECT row_id FROM latest_rows)\nORDER BY w.updated_at, w.episode_id", (Function1)var1_1, 3, arg_0 -> GetLatestProgressForSyncQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:getLatestProgressForSync";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, GetLatestProgressForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var3_3;
            void var2_2;
            void var1_1;
            UserDataQueries userDataQueries;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            long userId_ = ((Number)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)var1_1.userId)).longValue();
            $this$executeQuery.bindLong(0, Long.valueOf(userId_));
            $this$executeQuery.bindLong(1, Long.valueOf(userId_));
            var2_2.bindLong(2, Long.valueOf((long)var3_3));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B;\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n\u00a2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0001\u0010\u001a2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u00190\nH\u0016J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$HasAnyLocalListsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "user_id_", "user_id__", "user_id___", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IIIILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "getUser_id_", "getUser_id__", "getUser_id___", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class HasAnyLocalListsQuery<T>
    extends Query<T> {
        private final int user_id;
        private final int user_id_;
        private final int user_id__;
        private final int user_id___;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public HasAnyLocalListsQuery(UserDataQueries this$0, int user_id, int user_id_, int user_id__, int user_id___, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.user_id = var2_2;
            this.user_id_ = var3_3;
            this.user_id__ = user_id__;
            this.user_id___ = user_id___;
        }

        private int getUser_id() {
            return this.user_id;
        }

        private int getUser_id_() {
            return this.user_id_;
        }

        private int getUser_id__() {
            return this.user_id__;
        }

        private int getUser_id___() {
            return this.user_id___;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[4];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserFavorite";
            stringArray2[1] = "UserWatching";
            stringArray2[2] = "UserView";
            stringArray2[3] = "UserWatchLater";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[4];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserFavorite";
            stringArray2[1] = "UserWatching";
            stringArray2[2] = "UserView";
            stringArray2[3] = "UserWatchLater";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-2083572013), "SELECT (\n    (SELECT COUNT(*) FROM UserFavorite WHERE user_id = ?) +\n    (SELECT COUNT(*) FROM UserWatching WHERE user_id = ?) +\n    (SELECT COUNT(*) FROM UserView WHERE user_id = ?) +\n    (SELECT COUNT(*) FROM UserWatchLater WHERE user_id = ?)\n)", (Function1)var1_1, 4, arg_0 -> HasAnyLocalListsQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:hasAnyLocalLists";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, HasAnyLocalListsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.UserFavoriteAdapter.getUser_idAdapter().encode((Object)this$1.user_id));
            $this$executeQuery.bindLong(1, (Long)this$0.UserWatchingAdapter.getUser_idAdapter().encode((Object)this$1.user_id_));
            $this$executeQuery.bindLong(2, (Long)this$0.UserViewAdapter.getUser_idAdapter().encode((Object)this$1.user_id__));
            var2_2.bindLong(3, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)var1_1.user_id___));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsEpisodeViewedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsEpisodeViewedQuery<T>
    extends Query<T> {
        private final int episode_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public IsEpisodeViewedQuery(UserDataQueries this$0, int episode_id, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.episode_id = var2_2;
            this.user_id = var3_3;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "ViewedEpisodeEntity";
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
            stringArray[0] = "ViewedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1361891998), "SELECT EXISTS(SELECT 1 FROM ViewedEpisodeEntity WHERE episode_id = ? AND user_id = ?)", (Function1)var1_1, 2, arg_0 -> IsEpisodeViewedQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:isEpisodeViewed";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, IsEpisodeViewedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.ViewedEpisodeEntityAdapter.getEpisode_idAdapter().encode((Object)this$1.episode_id));
            var2_2.bindLong(1, (Long)userDataQueries.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsFavoriteQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsFavoriteQuery<T>
    extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public IsFavoriteQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.anime_id = var2_2;
            this.user_id = var3_3;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserFavorite";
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
            stringArray[0] = "UserFavorite";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(76722045), "SELECT COUNT(*) FROM UserFavorite WHERE anime_id = ? AND user_id = ?", (Function1)var1_1, 2, arg_0 -> IsFavoriteQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:isFavorite";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, IsFavoriteQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.UserFavoriteAdapter.getAnime_idAdapter().encode((Object)this$1.anime_id));
            var2_2.bindLong(1, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsViewQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsViewQuery<T>
    extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public IsViewQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.anime_id = var2_2;
            this.user_id = var3_3;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserView";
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
            stringArray[0] = "UserView";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1451214586), "SELECT COUNT(*) FROM UserView WHERE anime_id = ? AND user_id = ?", (Function1)var1_1, 2, arg_0 -> IsViewQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:isView";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, IsViewQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.UserViewAdapter.getAnime_idAdapter().encode((Object)this$1.anime_id));
            var2_2.bindLong(1, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsWatchLaterQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsWatchLaterQuery<T>
    extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public IsWatchLaterQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.anime_id = var2_2;
            this.user_id = var3_3;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatchLater";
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
            stringArray[0] = "UserWatchLater";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(105293982), "SELECT COUNT(*) FROM UserWatchLater WHERE anime_id = ? AND user_id = ?", (Function1)var1_1, 2, arg_0 -> IsWatchLaterQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:isWatchLater";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, IsWatchLaterQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.UserWatchLaterAdapter.getAnime_idAdapter().encode((Object)this$1.anime_id));
            var2_2.bindLong(1, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsWatchingQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsWatchingQuery<T>
    extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public IsWatchingQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.anime_id = var2_2;
            this.user_id = var3_3;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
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
            stringArray[0] = "UserWatching";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-428911980), "SELECT COUNT(*) FROM UserWatching WHERE anime_id = ? AND user_id = ?", (Function1)var1_1, 2, arg_0 -> IsWatchingQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:isWatching";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, IsWatchingQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.UserWatchingAdapter.getAnime_idAdapter().encode((Object)this$1.anime_id));
            var2_2.bindLong(1, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxFavoriteUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxFavoriteUpdatedAtQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public MaxFavoriteUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserFavorite";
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
            stringArray[0] = "UserFavorite";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-2061776667), "SELECT MAX(updated_at) FROM UserFavorite WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> MaxFavoriteUpdatedAtQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:maxFavoriteUpdatedAt";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxFavoriteUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxProgressUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxProgressUpdatedAtQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public MaxProgressUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "WatchProgressEntity";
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
            stringArray[0] = "WatchProgressEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-891755660), "SELECT MAX(updated_at) FROM WatchProgressEntity WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> MaxProgressUpdatedAtQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:maxProgressUpdatedAt";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxProgressUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxViewUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxViewUpdatedAtQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public MaxViewUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserView";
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
            stringArray[0] = "UserView";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-346565764), "SELECT MAX(updated_at) FROM UserView WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> MaxViewUpdatedAtQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:maxViewUpdatedAt";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxViewUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxWatchLaterUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxWatchLaterUpdatedAtQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public MaxWatchLaterUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatchLater";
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
            stringArray[0] = "UserWatchLater";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(288911332), "SELECT MAX(updated_at) FROM UserWatchLater WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> MaxWatchLaterUpdatedAtQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:maxWatchLaterUpdatedAt";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxWatchLaterUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxWatchingUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxWatchingUpdatedAtQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public MaxWatchingUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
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
            stringArray[0] = "UserWatching";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1335906386), "SELECT MAX(updated_at) FROM UserWatching WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> MaxWatchingUpdatedAtQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:maxWatchingUpdatedAt";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxWatchingUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectFavoritesForSyncQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectFavoritesForSyncQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserFavorite";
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
            stringArray[0] = "UserFavorite";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-65613344), "SELECT anime_id, updated_at FROM UserFavorite WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> SelectFavoritesForSyncQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectFavoritesForSync";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectFavoritesForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectFavoritesQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectFavoritesQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserFavorite";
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
            stringArray[0] = "UserFavorite";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1447462780), "SELECT anime_id FROM UserFavorite WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> SelectFavoritesQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectFavorites";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectFavoritesQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectFavoritesWithAnimeQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectFavoritesWithAnimeQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserFavorite";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserFavorite";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1165715242), "SELECT f.anime_id, a.name AS anime_name, a.name_alternative AS anime_name_alternative,\n       a.poster AS anime_poster, f.updated_at,\n       a.type AS anime_type,\n       (SELECT COUNT(*) FROM EpisodeEntity e WHERE e.anime_id = f.anime_id) AS episode_count\nFROM UserFavorite f\nINNER JOIN AnimeEntity a ON a.id = f.anime_id\nWHERE f.user_id = ?\nORDER BY f.updated_at DESC", (Function1)var1_1, 1, arg_0 -> SelectFavoritesWithAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectFavoritesWithAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectFavoritesWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserFavoriteAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFollowedAnimeIdsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "userId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectFollowedAnimeIdsQuery<T>
    extends Query<T> {
        private final int userId;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectFollowedAnimeIdsQuery(UserDataQueries this$0, int userId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.userId = var2_2;
        }

        private int getUserId() {
            return this.userId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
            stringArray2[1] = "UserWatchLater";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
            stringArray2[1] = "UserWatchLater";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1614865159), "SELECT anime_id FROM UserWatching WHERE user_id = ?\nUNION\nSELECT anime_id FROM UserWatchLater WHERE user_id = ?", (Function1)var1_1, 2, arg_0 -> SelectFollowedAnimeIdsQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectFollowedAnimeIds";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectFollowedAnimeIdsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var3_3;
            void var2_2;
            void var1_1;
            UserDataQueries userDataQueries;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            long userId_ = ((Number)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)var1_1.userId)).longValue();
            $this$executeQuery.bindLong(0, Long.valueOf(userId_));
            var2_2.bindLong(1, Long.valueOf((long)var3_3));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectKeepWatchingWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "userId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectKeepWatchingWithAnimeQuery<T>
    extends Query<T> {
        private final int userId;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectKeepWatchingWithAnimeQuery(UserDataQueries this$0, int userId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.userId = var2_2;
        }

        private int getUserId() {
            return this.userId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "WatchProgressEntity";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "WatchProgressEntity";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1029580413), "WITH latest_time AS (\n    SELECT anime_id, MAX(COALESCE(julianday(updated_at), 0)) AS newest\n    FROM WatchProgressEntity\n    WHERE user_id = ?\n    GROUP BY anime_id\n),\nlatest_rows AS (\n    SELECT w.anime_id, MAX(w.rowid) AS row_id\n    FROM WatchProgressEntity w\n    INNER JOIN latest_time t ON t.anime_id = w.anime_id\n        AND COALESCE(julianday(w.updated_at), 0) = t.newest\n    WHERE w.user_id = ?\n    GROUP BY w.anime_id\n)\nSELECT w.episode_id, w.anime_id, w.episode_number, w.position_ms, w.duration_ms, w.completed, w.updated_at,\n       a.name AS anime_name, a.poster AS anime_poster, a.banner AS anime_banner,\n       (SELECT MIN(e.number) FROM EpisodeEntity e\n        WHERE e.anime_id = w.anime_id AND e.number > w.episode_number) AS next_episode_number\nFROM WatchProgressEntity w\nINNER JOIN AnimeEntity a ON a.id = w.anime_id\nWHERE w.user_id = ?\nAND w.rowid IN (SELECT row_id FROM latest_rows)\nAND (w.position_ms >= 1 OR w.completed = 1)\nAND (w.completed = 0 OR COALESCE(a.status, -1) <> 0 OR NOT EXISTS (\n    SELECT 1 FROM EpisodeEntity played\n    WHERE played.id = w.episode_id AND played.anime_id = w.anime_id\n      AND NOT EXISTS (SELECT 1 FROM EpisodeEntity later\n                      WHERE later.anime_id = played.anime_id AND later.number > played.number)\n))\nORDER BY COALESCE(julianday(w.updated_at), 0) DESC, w.rowid DESC", (Function1)var1_1, 3, arg_0 -> SelectKeepWatchingWithAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectKeepWatchingWithAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectKeepWatchingWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var3_3;
            void var2_2;
            void var1_1;
            UserDataQueries userDataQueries;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            long userId_ = ((Number)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)var1_1.userId)).longValue();
            $this$executeQuery.bindLong(0, Long.valueOf(userId_));
            $this$executeQuery.bindLong(1, Long.valueOf(userId_));
            var2_2.bindLong(2, Long.valueOf((long)var3_3));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectProgressByAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectProgressByAnimeQuery<T>
    extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectProgressByAnimeQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.anime_id = var2_2;
            this.user_id = var3_3;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "WatchProgressEntity";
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
            stringArray[0] = "WatchProgressEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1481174051), "SELECT WatchProgressEntity.episode_id, WatchProgressEntity.user_id, WatchProgressEntity.anime_id, WatchProgressEntity.episode_number, WatchProgressEntity.position_ms, WatchProgressEntity.duration_ms, WatchProgressEntity.updated_at, WatchProgressEntity.completed FROM WatchProgressEntity WHERE anime_id = ? AND user_id = ?\nORDER BY COALESCE(julianday(updated_at), 0) DESC, rowid DESC LIMIT 1", (Function1)var1_1, 2, arg_0 -> SelectProgressByAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectProgressByAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectProgressByAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.WatchProgressEntityAdapter.getAnime_idAdapter().encode((Object)this$1.anime_id));
            var2_2.bindLong(1, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectProgressByEpisodeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectProgressByEpisodeQuery<T>
    extends Query<T> {
        private final int episode_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectProgressByEpisodeQuery(UserDataQueries this$0, int episode_id, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.episode_id = var2_2;
            this.user_id = var3_3;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "WatchProgressEntity";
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
            stringArray[0] = "WatchProgressEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1833376548), "SELECT WatchProgressEntity.episode_id, WatchProgressEntity.user_id, WatchProgressEntity.anime_id, WatchProgressEntity.episode_number, WatchProgressEntity.position_ms, WatchProgressEntity.duration_ms, WatchProgressEntity.updated_at, WatchProgressEntity.completed FROM WatchProgressEntity WHERE episode_id = ? AND user_id = ?", (Function1)var1_1, 2, arg_0 -> SelectProgressByEpisodeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectProgressByEpisode";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectProgressByEpisodeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.WatchProgressEntityAdapter.getEpisode_idAdapter().encode((Object)this$1.episode_id));
            var2_2.bindLong(1, (Long)userDataQueries.WatchProgressEntityAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectSearchedAnimesQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "value", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;JLkotlin/jvm/functions/Function1;)V", "getValue", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectSearchedAnimesQuery<T>
    extends Query<T> {
        private final long value;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectSearchedAnimesQuery(UserDataQueries this$0, long value, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.value = var2_2;
        }

        private long getValue() {
            return this.value;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "SearchedAnimeEntity";
            stringArray2[1] = "AnimeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "SearchedAnimeEntity";
            stringArray2[1] = "AnimeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-111192167), "SELECT s.anime_id, s.visited_at, a.name, a.poster FROM SearchedAnimeEntity s\nINNER JOIN AnimeEntity a ON a.id = s.anime_id\nORDER BY s.visited_at DESC\nLIMIT ?", (Function1)var1_1, 1, arg_0 -> SelectSearchedAnimesQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectSearchedAnimes";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(SelectSearchedAnimesQuery this$0, SqlPreparedStatement $this$executeQuery) {
            SelectSearchedAnimesQuery selectSearchedAnimesQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindLong(0, Long.valueOf(selectSearchedAnimesQuery.value));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewedEpisodeIdsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectViewedEpisodeIdsQuery<T>
    extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectViewedEpisodeIdsQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.anime_id = var2_2;
            this.user_id = var3_3;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "ViewedEpisodeEntity";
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
            stringArray[0] = "ViewedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-833304300), "SELECT episode_id FROM ViewedEpisodeEntity WHERE anime_id = ? AND user_id = ?", (Function1)var1_1, 2, arg_0 -> SelectViewedEpisodeIdsQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectViewedEpisodeIds";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectViewedEpisodeIdsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.ViewedEpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.anime_id));
            var2_2.bindLong(1, (Long)userDataQueries.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectViewsForSyncQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectViewsForSyncQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserView";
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
            stringArray[0] = "UserView";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1233405079), "SELECT anime_id, updated_at FROM UserView WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> SelectViewsForSyncQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectViewsForSync";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectViewsForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectViewsQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectViewsQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserView";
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
            stringArray[0] = "UserView";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1102952677), "SELECT anime_id FROM UserView WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> SelectViewsQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectViews";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectViewsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectViewsWithAnimeQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectViewsWithAnimeQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserView";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserView";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-95677837), "SELECT v.anime_id, a.name AS anime_name, a.name_alternative AS anime_name_alternative,\n       a.poster AS anime_poster, v.updated_at,\n       a.type AS anime_type,\n       (SELECT COUNT(*) FROM EpisodeEntity e WHERE e.anime_id = v.anime_id) AS episode_count\nFROM UserView v\nINNER JOIN AnimeEntity a ON a.id = v.anime_id\nWHERE v.user_id = ?\nORDER BY v.updated_at DESC", (Function1)var1_1, 1, arg_0 -> SelectViewsWithAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectViewsWithAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectViewsWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserViewAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchLaterForSyncQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectWatchLaterForSyncQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatchLater";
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
            stringArray[0] = "UserWatchLater";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-308241804), "SELECT anime_id, updated_at FROM UserWatchLater WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> SelectWatchLaterForSyncQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectWatchLaterForSync";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchLaterForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchLaterQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectWatchLaterQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatchLater";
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
            stringArray[0] = "UserWatchLater";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1763143280), "SELECT anime_id FROM UserWatchLater WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> SelectWatchLaterQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectWatchLater";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchLaterQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchLaterWithAnimeQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectWatchLaterWithAnimeQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatchLater";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatchLater";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-72000834), "SELECT wl.anime_id, a.name AS anime_name, a.name_alternative AS anime_name_alternative,\n       a.poster AS anime_poster, wl.updated_at,\n       a.type AS anime_type,\n       (SELECT COUNT(*) FROM EpisodeEntity e WHERE e.anime_id = wl.anime_id) AS episode_count\nFROM UserWatchLater wl\nINNER JOIN AnimeEntity a ON a.id = wl.anime_id\nWHERE wl.user_id = ?\nORDER BY wl.updated_at DESC", (Function1)var1_1, 1, arg_0 -> SelectWatchLaterWithAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectWatchLaterWithAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchLaterWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserWatchLaterAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchingForSyncQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectWatchingForSyncQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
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
            stringArray[0] = "UserWatching";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1471769794), "SELECT anime_id, updated_at FROM UserWatching WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> SelectWatchingForSyncQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectWatchingForSync";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchingForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchingQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectWatchingQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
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
            stringArray[0] = "UserWatching";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(2080072934), "SELECT anime_id FROM UserWatching WHERE user_id = ?", (Function1)var1_1, 1, arg_0 -> SelectWatchingQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectWatching";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchingQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchingWithAnimeQuery<T>
    extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectWatchingWithAnimeQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.user_id = var2_2;
        }

        private int getUser_id() {
            return this.user_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1530902264), "SELECT w.anime_id, a.name AS anime_name, a.name_alternative AS anime_name_alternative,\n       a.poster AS anime_poster, w.updated_at,\n       a.type AS anime_type,\n       (SELECT COUNT(*) FROM EpisodeEntity e WHERE e.anime_id = w.anime_id) AS episode_count\nFROM UserWatching w\nINNER JOIN AnimeEntity a ON a.id = w.anime_id\nWHERE w.user_id = ?\nORDER BY COALESCE(julianday(w.updated_at), 0) DESC, w.rowid DESC", (Function1)var1_1, 1, arg_0 -> SelectWatchingWithAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:selectWatchingWithAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchingWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)userDataQueries.UserWatchingAdapter.getUser_idAdapter().encode((Object)var1_1.user_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0001\u0010\u00182\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00170\tH\u0016J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$ShouldAutoCompleteAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episodeId", "", "userId", "animeId", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IIILkotlin/jvm/functions/Function1;)V", "getEpisodeId", "()I", "getUserId", "getAnimeId", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class ShouldAutoCompleteAnimeQuery<T>
    extends Query<T> {
        private final int episodeId;
        private final int userId;
        private final int animeId;
        private /* synthetic */ UserDataQueries this$0;

        /*
         * WARNING - void declaration
         */
        public ShouldAutoCompleteAnimeQuery(UserDataQueries this$0, int episodeId, int userId, int animeId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.episodeId = var2_2;
            this.userId = var3_3;
            this.animeId = animeId;
        }

        private int getEpisodeId() {
            return this.episodeId;
        }

        private int getUserId() {
            return this.userId;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().addListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final void removeListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "UserWatching";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1294915234), "SELECT EXISTS(\n    SELECT 1\n    FROM UserWatching watching\n    INNER JOIN AnimeEntity anime ON anime.id = watching.anime_id\n    INNER JOIN EpisodeEntity episode\n        ON episode.id = ? AND episode.anime_id = watching.anime_id\n    WHERE watching.user_id = ?\n      AND watching.anime_id = ?\n      AND anime.status = 0\n      AND NOT EXISTS (\n          SELECT 1 FROM EpisodeEntity later\n          WHERE later.anime_id = episode.anime_id\n            AND later.number > episode.number\n      )\n)", (Function1)var1_1, 3, arg_0 -> ShouldAutoCompleteAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "UserData.sq:shouldAutoCompleteAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(UserDataQueries this$0, ShouldAutoCompleteAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            UserDataQueries userDataQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getIdAdapter().encode((Object)this$1.episodeId));
            $this$executeQuery.bindLong(1, (Long)this$0.UserWatchingAdapter.getUser_idAdapter().encode((Object)this$1.userId));
            var2_2.bindLong(2, (Long)userDataQueries.UserWatchingAdapter.getAnime_idAdapter().encode((Object)var1_1.animeId));
            return Unit.INSTANCE;
        }
    }
}

