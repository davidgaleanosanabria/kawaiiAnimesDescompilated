/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.ColumnAdapter
 *  app.cash.sqldelight.Query
 *  app.cash.sqldelight.Query$Listener
 *  app.cash.sqldelight.QueryKt
 *  app.cash.sqldelight.Transacter
 *  app.cash.sqldelight.Transacter$DefaultImpls
 *  app.cash.sqldelight.TransacterImpl
 *  app.cash.sqldelight.TransactionWithReturn
 *  app.cash.sqldelight.db.QueryResult
 *  app.cash.sqldelight.db.SqlCursor
 *  app.cash.sqldelight.db.SqlDriver
 *  app.cash.sqldelight.db.SqlPreparedStatement
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function6
 *  kotlin.jvm.functions.Function9
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.QueryKt;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.TransactionWithReturn;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.darkdeveloper.kawaiianimes.db.CountByAnimeIds;
import com.darkdeveloper.kawaiianimes.db.EpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.EpisodeQueries;
import com.darkdeveloper.kawaiianimes.db.GetMaxId;
import com.darkdeveloper.kawaiianimes.db.PlayerEntity;
import com.darkdeveloper.kawaiianimes.db.SelectByAnimeAndNumberWithAnime;
import com.darkdeveloper.kawaiianimes.db.SelectRecentWithAnime;
import com.darkdeveloper.kawaiianimes.db.episode.GetMaxIdAtUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.episode.GetMaxUpdatedAt;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00a6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\fBCDEFGHIJKLMB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u00ac\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u00ac\u0001\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\u0015\u001a\u00020\u000fJ\u00ac\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010 \u001a\u00020\u001fJ\u00a4\u0001\u0010!\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000bJ\u00b4\u0001\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fJ\u00b4\u0001\u0010$\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fJ\u00b4\u0001\u0010&\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fJ\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\u0006\u0010(\u001a\u00020\u000fJ\u00ef\u0001\u0010)\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\u00ce\u0001\u0010\u0010\u001a\u00c9\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(,\u0012\u0015\u0012\u0013\u0018\u00010\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H\f0*J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020.0\u000b2\u0006\u0010 \u001a\u00020\u001fJ\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000b2\u0006\u0010\u0015\u001a\u00020\u000fJ\\\u00100\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(3\u0012\u0004\u0012\u0002H\f02J\u001a\u00100\u001a\b\u0012\u0004\u0012\u0002040\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f01J\u00f7\u0001\u00105\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u00ce\u0001\u0010\u0010\u001a\u00c9\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(,\u0012\u0015\u0012\u0013\u0018\u00010\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H\f0*J\u001c\u00105\u001a\b\u0012\u0004\u0012\u0002060\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fJ;\u00107\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(9\u0012\u0004\u0012\u0002H\f08J\f\u00107\u001a\b\u0012\u0004\u0012\u00020:0\u000bJ;\u0010;\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0016\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(9\u0012\u0004\u0012\u0002H\f08J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u000bJC\u0010=\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00162#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f\u00a2\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(9\u0012\u0004\u0012\u0002H\f08J\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u000b2\u0006\u0010\u001a\u001a\u00020\u0016J\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001f0@2\u0006\u0010\u000e\u001a\u00020\u000fJ4\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001f0@2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bO\u0012\b\bP\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006N"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "PlayerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;)V", "selectById", "Lapp/cash/sqldelight/Query;", "T", "", "id", "", "mapper", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "number", "anime_id", "", "created_at", "", "ad_rewarded", "updated_at", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity;", "selectByAnimeId", "selectRecent", "value", "", "value_", "selectCalendarLatestEpisodes", "selectByAnimeAndNumber", "animeId", "selectPrevious", "currentNumber", "selectNext", "selectLanguagesForEpisode", "episode_id", "selectRecentWithAnime", "Lkotlin/Function9;", "anime_name", "anime_poster", "anime_banner", "Lcom/darkdeveloper/kawaiianimes/db/SelectRecentWithAnime;", "countByAnime", "countByAnimeIds", "", "Lkotlin/Function2;", "episode_count", "Lcom/darkdeveloper/kawaiianimes/db/CountByAnimeIds;", "selectByAnimeAndNumberWithAnime", "Lcom/darkdeveloper/kawaiianimes/db/SelectByAnimeAndNumberWithAnime;", "getMaxId", "Lkotlin/Function1;", "MAX", "Lcom/darkdeveloper/kawaiianimes/db/GetMaxId;", "getMaxUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/episode/GetMaxUpdatedAt;", "getMaxIdAtUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/episode/GetMaxIdAtUpdatedAt;", "markAdRewarded", "Lapp/cash/sqldelight/db/QueryResult;", "upsert", "SelectByIdQuery", "SelectByAnimeIdQuery", "SelectRecentQuery", "SelectByAnimeAndNumberQuery", "SelectPreviousQuery", "SelectNextQuery", "SelectLanguagesForEpisodeQuery", "SelectRecentWithAnimeQuery", "CountByAnimeQuery", "CountByAnimeIdsQuery", "SelectByAnimeAndNumberWithAnimeQuery", "GetMaxIdAtUpdatedAtQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nEpisodeQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeQueries.kt\ncom/darkdeveloper/kawaiianimes/db/EpisodeQueries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,625:1\n1#2:626\n*E\n"})
public final class EpisodeQueries
extends TransacterImpl {
    private final EpisodeEntity.Adapter EpisodeEntityAdapter;
    private final PlayerEntity.Adapter PlayerEntityAdapter;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeQueries(SqlDriver driver, EpisodeEntity.Adapter EpisodeEntityAdapter, PlayerEntity.Adapter PlayerEntityAdapter) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)EpisodeEntityAdapter, (String)"EpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter((Object)PlayerEntityAdapter, (String)"PlayerEntityAdapter");
        super((SqlDriver)var1_1);
        this.EpisodeEntityAdapter = var2_2;
        this.PlayerEntityAdapter = var3_3;
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectById(int id, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByIdQuery(this, (int)var1_1, arg_0 -> EpisodeQueries.selectById$lambda$0((Function6)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<EpisodeEntity> selectById(int id) {
        void var1_1;
        Function6 function6 = selectById.2.INSTANCE;
        void var2_4 = var1_1;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectByIdQuery(episodeQueries, (int)var2_4, arg_0 -> EpisodeQueries.selectById$lambda$0(function6, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectByAnimeId(int anime_id, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByAnimeIdQuery(this, (int)var1_1, arg_0 -> EpisodeQueries.selectByAnimeId$lambda$0((Function6)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<EpisodeEntity> selectByAnimeId(int anime_id) {
        void var1_1;
        Function6 function6 = selectByAnimeId.2.INSTANCE;
        void var2_4 = var1_1;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectByAnimeIdQuery(episodeQueries, (int)var2_4, arg_0 -> EpisodeQueries.selectByAnimeId$lambda$0(function6, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectRecent(long value, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        void var3_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectRecentQuery(this, (long)var1_1, arg_0 -> EpisodeQueries.selectRecent$lambda$0((Function6)var3_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<EpisodeEntity> selectRecent(long value_) {
        void var1_1;
        Function6 function6 = selectRecent.2.INSTANCE;
        void var4_4 = var1_1;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectRecentQuery(episodeQueries, (long)var4_4, arg_0 -> EpisodeQueries.selectRecent$lambda$0(function6, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectCalendarLatestEpisodes(Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        String[] stringArray = new String[3];
        String[] stringArray2 = stringArray;
        stringArray[0] = "EpisodeEntity";
        stringArray2[1] = "AnimeEntity";
        stringArray2[2] = "PlayerEntity";
        return QueryKt.Query((int)-1820967026, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"Episode.sq", (String)"selectCalendarLatestEpisodes", (String)"SELECT e.id, e.number, e.anime_id, e.created_at, e.ad_rewarded, e.updated_at FROM AnimeEntity a\nINNER JOIN EpisodeEntity e ON e.id = (\n    SELECT candidate.id FROM EpisodeEntity candidate\n    WHERE candidate.anime_id = a.id\n      AND EXISTS (SELECT 1 FROM PlayerEntity WHERE episode_id = candidate.id)\n    ORDER BY candidate.number DESC, candidate.id DESC LIMIT 1\n)\nWHERE a.status = 1 AND a.broadcast BETWEEN 1 AND 7", arg_0 -> EpisodeQueries.selectCalendarLatestEpisodes$lambda$0((Function6)var1_1, this, arg_0));
    }

    public final Query<EpisodeEntity> selectCalendarLatestEpisodes() {
        Function6 function6 = selectCalendarLatestEpisodes.2.INSTANCE;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        String[] stringArray = new String[3];
        String[] stringArray2 = stringArray;
        stringArray[0] = "EpisodeEntity";
        stringArray2[1] = "AnimeEntity";
        stringArray2[2] = "PlayerEntity";
        return QueryKt.Query((int)-1820967026, (String[])stringArray2, (SqlDriver)episodeQueries.getDriver(), (String)"Episode.sq", (String)"selectCalendarLatestEpisodes", (String)"SELECT e.id, e.number, e.anime_id, e.created_at, e.ad_rewarded, e.updated_at FROM AnimeEntity a\nINNER JOIN EpisodeEntity e ON e.id = (\n    SELECT candidate.id FROM EpisodeEntity candidate\n    WHERE candidate.anime_id = a.id\n      AND EXISTS (SELECT 1 FROM PlayerEntity WHERE episode_id = candidate.id)\n    ORDER BY candidate.number DESC, candidate.id DESC LIMIT 1\n)\nWHERE a.status = 1 AND a.broadcast BETWEEN 1 AND 7", arg_0 -> EpisodeQueries.selectCalendarLatestEpisodes$lambda$0(function6, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectByAnimeAndNumber(int animeId, int number, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByAnimeAndNumberQuery(this, (int)var1_1, (int)var2_2, arg_0 -> EpisodeQueries.selectByAnimeAndNumber$lambda$0((Function6)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<EpisodeEntity> selectByAnimeAndNumber(int animeId, int number) {
        void var1_1;
        void var2_3;
        Function6 function6 = selectByAnimeAndNumber.2.INSTANCE;
        void var3_5 = var2_3;
        var2_3 = var1_1;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectByAnimeAndNumberQuery(episodeQueries, (int)var2_3, (int)var3_5, arg_0 -> EpisodeQueries.selectByAnimeAndNumber$lambda$0(function6, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectPrevious(int animeId, int currentNumber, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectPreviousQuery(this, (int)var1_1, (int)var2_2, arg_0 -> EpisodeQueries.selectPrevious$lambda$0((Function6)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<EpisodeEntity> selectPrevious(int animeId, int currentNumber) {
        void var1_1;
        void var2_3;
        Function6 function6 = selectPrevious.2.INSTANCE;
        void var3_5 = var2_3;
        var2_3 = var1_1;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectPreviousQuery(episodeQueries, (int)var2_3, (int)var3_5, arg_0 -> EpisodeQueries.selectPrevious$lambda$0(function6, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectNext(int animeId, int currentNumber, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectNextQuery(this, (int)var1_1, (int)var2_2, arg_0 -> EpisodeQueries.selectNext$lambda$0((Function6)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<EpisodeEntity> selectNext(int animeId, int currentNumber) {
        void var1_1;
        void var2_3;
        Function6 function6 = selectNext.2.INSTANCE;
        void var3_5 = var2_3;
        var2_3 = var1_1;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function6, (String)"mapper");
        return new SelectNextQuery(episodeQueries, (int)var2_3, (int)var3_5, arg_0 -> EpisodeQueries.selectNext$lambda$0(function6, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<String> selectLanguagesForEpisode(int episode_id) {
        void var1_1;
        return new SelectLanguagesForEpisodeQuery(this, (int)var1_1, EpisodeQueries::selectLanguagesForEpisode$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectRecentWithAnime(long value, Function9<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? super String, ? super String, ? super String, ? extends T> mapper) {
        void var3_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectRecentWithAnimeQuery(this, (long)var1_1, arg_0 -> EpisodeQueries.selectRecentWithAnime$lambda$0((Function9)var3_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectRecentWithAnime> selectRecentWithAnime(long value_) {
        void var1_1;
        Function9 function9 = selectRecentWithAnime.2.INSTANCE;
        void var4_4 = var1_1;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function9, (String)"mapper");
        return new SelectRecentWithAnimeQuery(episodeQueries, (long)var4_4, arg_0 -> EpisodeQueries.selectRecentWithAnime$lambda$0(function9, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> countByAnime(int anime_id) {
        void var1_1;
        return new CountByAnimeQuery(this, (int)var1_1, EpisodeQueries::countByAnime$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> countByAnimeIds(Collection<Integer> anime_id, Function2<? super Integer, ? super Long, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(anime_id, (String)"anime_id");
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new CountByAnimeIdsQuery(this, (Collection<Integer>)var1_1, arg_0 -> EpisodeQueries.countByAnimeIds$lambda$0((Function2)var2_2, this, arg_0));
    }

    public final Query<CountByAnimeIds> countByAnimeIds(Collection<Integer> anime_id) {
        EpisodeQueries episodeQueries;
        Intrinsics.checkNotNullParameter(anime_id, (String)"anime_id");
        Function2 function2 = countByAnimeIds.2.INSTANCE;
        void var2_3 = episodeQueries;
        episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)var2_3, (String)"anime_id");
        Intrinsics.checkNotNullParameter((Object)function2, (String)"mapper");
        return new CountByAnimeIdsQuery(episodeQueries, (Collection<Integer>)var2_3, arg_0 -> EpisodeQueries.countByAnimeIds$lambda$0(function2, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectByAnimeAndNumberWithAnime(int animeId, int number, Function9<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? super String, ? super String, ? super String, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByAnimeAndNumberWithAnimeQuery(this, (int)var1_1, (int)var2_2, arg_0 -> EpisodeQueries.selectByAnimeAndNumberWithAnime$lambda$0((Function9)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<SelectByAnimeAndNumberWithAnime> selectByAnimeAndNumberWithAnime(int animeId, int number) {
        void var1_1;
        void var2_3;
        Function9 function9 = selectByAnimeAndNumberWithAnime.2.INSTANCE;
        void var3_5 = var2_3;
        var2_3 = var1_1;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function9, (String)"mapper");
        return new SelectByAnimeAndNumberWithAnimeQuery(episodeQueries, (int)var2_3, (int)var3_5, arg_0 -> EpisodeQueries.selectByAnimeAndNumberWithAnime$lambda$0(function9, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> getMaxId(Function1<? super Integer, ? extends T> mapper) {
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "EpisodeEntity";
        return QueryKt.Query((int)-1940690306, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"Episode.sq", (String)"getMaxId", (String)"SELECT MAX(id) FROM EpisodeEntity", arg_0 -> EpisodeQueries.getMaxId$lambda$0((Function1)var1_1, this, arg_0));
    }

    private Query<GetMaxId> getMaxId() {
        Function1 function1 = getMaxId.2.INSTANCE;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "EpisodeEntity";
        return QueryKt.Query((int)-1940690306, (String[])stringArray2, (SqlDriver)episodeQueries.getDriver(), (String)"Episode.sq", (String)"getMaxId", (String)"SELECT MAX(id) FROM EpisodeEntity", arg_0 -> EpisodeQueries.getMaxId$lambda$0(function1, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> getMaxUpdatedAt(Function1<? super String, ? extends T> mapper) {
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "EpisodeEntity";
        return QueryKt.Query((int)92275595, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"Episode.sq", (String)"getMaxUpdatedAt", (String)"SELECT MAX(updated_at) FROM EpisodeEntity", arg_0 -> EpisodeQueries.getMaxUpdatedAt$lambda$0((Function1)var1_1, arg_0));
    }

    public final Query<GetMaxUpdatedAt> getMaxUpdatedAt() {
        Function1 function1 = getMaxUpdatedAt.2.INSTANCE;
        EpisodeQueries episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "EpisodeEntity";
        return QueryKt.Query((int)92275595, (String[])stringArray2, (SqlDriver)episodeQueries.getDriver(), (String)"Episode.sq", (String)"getMaxUpdatedAt", (String)"SELECT MAX(updated_at) FROM EpisodeEntity", arg_0 -> EpisodeQueries.getMaxUpdatedAt$lambda$0(function1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> getMaxIdAtUpdatedAt(String updated_at, Function1<? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new GetMaxIdAtUpdatedAtQuery(this, (String)var1_1, arg_0 -> EpisodeQueries.getMaxIdAtUpdatedAt$lambda$0((Function1)var2_2, this, arg_0));
    }

    public final Query<GetMaxIdAtUpdatedAt> getMaxIdAtUpdatedAt(String updated_at) {
        EpisodeQueries episodeQueries;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Function1 function1 = getMaxIdAtUpdatedAt.2.INSTANCE;
        void var2_3 = episodeQueries;
        episodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)var2_3, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"mapper");
        return new GetMaxIdAtUpdatedAtQuery(episodeQueries, (String)var2_3, arg_0 -> EpisodeQueries.getMaxIdAtUpdatedAt$lambda$0(function1, episodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> markAdRewarded(int id) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1570485549), "UPDATE EpisodeEntity SET ad_rewarded = 1 WHERE id = ?", 1, arg_0 -> EpisodeQueries.markAdRewarded$lambda$0(this, id, arg_0));
        this.notifyQueries(-1570485549, EpisodeQueries::markAdRewarded$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> upsert(int number, int anime_id, String created_at, String updated_at, int id) {
        void var3_4;
        void var2_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)created_at, (String)"created_at");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Object object = Transacter.DefaultImpls.transactionWithResult$default((Transacter)((Transacter)this), (boolean)false, arg_0 -> EpisodeQueries.upsert$lambda$0(this, (int)var1_1, (int)var2_3, (String)var3_4, updated_at, id, arg_0), (int)1, null);
        QueryResult cfr_ignored_0 = (QueryResult)object;
        this.notifyQueries(766482692, EpisodeQueries::upsert$lambda$1$0);
        return (QueryResult)object;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectById$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        return function6.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectByAnimeId$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        return function6.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectRecent$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        return function6.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectCalendarLatestEpisodes$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        return function6.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectByAnimeAndNumber$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        return function6.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectPrevious$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        return function6.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectNext$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Function6 function6;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = var2_2.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        return function6.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3);
    }

    private static final String selectLanguagesForEpisode$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = sqlCursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectRecentWithAnime$lambda$0(Function9 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        void var2_2;
        Function9 function9;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = cursor.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(6);
        Intrinsics.checkNotNull((Object)string4);
        return function9.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3, (Object)string4, (Object)cursor.getString(7), (Object)var2_2.getString(8));
    }

    private static final long countByAnime$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object countByAnimeIds$lambda$0(Function2 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Function2 function2;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        Long l2 = var2_2.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        return function2.invoke(object, (Object)l2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectByAnimeAndNumberWithAnime$lambda$0(Function9 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        void var2_2;
        Function9 function9;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        ColumnAdapter<Integer, Long> columnAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = var1_1.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        String string2 = cursor.getString(3);
        Intrinsics.checkNotNull((Object)string2);
        Boolean bl = cursor.getBoolean(4);
        Intrinsics.checkNotNull((Object)bl);
        String string3 = cursor.getString(5);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(6);
        Intrinsics.checkNotNull((Object)string4);
        return function9.invoke(object, object2, object3, (Object)string2, (Object)bl, (Object)string3, (Object)string4, (Object)cursor.getString(7), (Object)var2_2.getString(8));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object getMaxId$lambda$0(Function1 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Integer n;
        void var2_2;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Function1 function12 = function1;
        Long l = var2_2.getLong(0);
        if (l != null) {
            void var3_3;
            void var1_1;
            long it = ((Number)l).longValue();
            function1 = function12;
            n = ((Number)var1_1.EpisodeEntityAdapter.getIdAdapter().decode((Object)((long)var3_3))).intValue();
            function12 = function1;
        } else {
            n = null;
        }
        return function12.invoke(n);
    }

    /*
     * WARNING - void declaration
     */
    private static final Object getMaxUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        return function1.invoke((Object)var1_1.getString(0));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object getMaxIdAtUpdatedAt$lambda$0(Function1 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Integer n;
        void var2_2;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Function1 function12 = function1;
        Long l = var2_2.getLong(0);
        if (l != null) {
            void var3_3;
            void var1_1;
            long it = ((Number)l).longValue();
            function1 = function12;
            n = ((Number)var1_1.EpisodeEntityAdapter.getIdAdapter().decode((Object)((long)var3_3))).intValue();
            function12 = function1;
        } else {
            n = null;
        }
        return function12.invoke(n);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit markAdRewarded$lambda$0(EpisodeQueries this$0, int $id, SqlPreparedStatement $this$execute) {
        void var1_1;
        EpisodeQueries episodeQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)episodeQueries.EpisodeEntityAdapter.getIdAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit markAdRewarded$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"EpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsert$lambda$0$0(EpisodeQueries this$0, int $number, int $anime_id, String $created_at, String $updated_at, int $id, SqlPreparedStatement $this$execute) {
        EpisodeQueries episodeQueries;
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getNumberAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindString(2, (String)var3_3);
        $this$execute.bindString(3, $updated_at);
        $this$execute.bindLong(4, (Long)episodeQueries.EpisodeEntityAdapter.getIdAdapter().encode((Object)$id));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit upsert$lambda$0$1(EpisodeQueries this$0, int $id, int $number, int $anime_id, String $created_at, String $updated_at, SqlPreparedStatement $this$execute) {
        void var3_3;
        EpisodeQueries episodeQueries;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getIdAdapter().encode((Object)((int)var1_1)));
        $this$execute.bindLong(1, (Long)this$0.EpisodeEntityAdapter.getNumberAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindLong(2, (Long)episodeQueries.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)((int)var3_3)));
        $this$execute.bindString(3, $created_at);
        $this$execute.bindString(4, $updated_at);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final QueryResult upsert$lambda$0(EpisodeQueries this$0, int $number, int $anime_id, String $created_at, String $updated_at, int $id, TransactionWithReturn $this$transactionWithResult) {
        void var3_3;
        void var2_2;
        void var1_1;
        EpisodeQueries episodeQueries;
        Intrinsics.checkNotNullParameter((Object)$this$transactionWithResult, (String)"$this$transactionWithResult");
        this$0.getDriver().execute(Integer.valueOf(-2144504907), "UPDATE EpisodeEntity SET\n        number = ?,\n        anime_id = ?,\n        created_at = ?,\n        updated_at = ?\n    WHERE id = ?", 5, arg_0 -> EpisodeQueries.upsert$lambda$0$0(this$0, $number, $anime_id, $created_at, $updated_at, $id, arg_0));
        return this$0.getDriver().execute(Integer.valueOf(-2144504906), "INSERT OR IGNORE INTO EpisodeEntity(id, number, anime_id, created_at, updated_at)\n    VALUES (?, ?, ?, ?, ?)", 5, arg_0 -> EpisodeQueries.upsert$lambda$0$1(episodeQueries, $id, (int)var1_1, (int)var2_2, (String)var3_3, $updated_at, arg_0));
    }

    private static final Unit upsert$lambda$1$0(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"EpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ String access$createArguments(EpisodeQueries $this, int count) {
        void var1_1;
        return $this.createArguments((int)var1_1);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J.\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\u0004\b\u0001\u0010\u00152\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00150\u00140\bH\u0016J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeIdsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V", "getAnime_id", "()Ljava/util/Collection;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nEpisodeQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeQueries.kt\ncom/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeIdsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,625:1\n2199#2,2:626\n*S KotlinDebug\n*F\n+ 1 EpisodeQueries.kt\ncom/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeIdsQuery\n*L\n568#1:626,2\n*E\n"})
    private final class CountByAnimeIdsQuery<T>
    extends Query<T> {
        private final Collection<Integer> anime_id;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public CountByAnimeIdsQuery(EpisodeQueries this$0, Collection<Integer> anime_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(anime_id, (String)"anime_id");
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.anime_id = var2_2;
        }

        private Collection<Integer> getAnime_id() {
            return this.anime_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            void var2_2;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            String anime_idIndexes = EpisodeQueries.access$createArguments(this.this$0, this.anime_id.size());
            CountByAnimeIdsQuery countByAnimeIdsQuery = this;
            return this.this$0.getDriver().executeQuery(null, StringsKt.trimMargin$default((String)("\n          |SELECT anime_id, COUNT(*) AS episode_count\n          |FROM EpisodeEntity\n          |WHERE anime_id IN " + (String)var2_2 + "\n          |GROUP BY anime_id\n          "), null, (int)1, null), (Function1)var1_1, this.anime_id.size(), arg_0 -> CountByAnimeIdsQuery.execute$lambda$0(countByAnimeIdsQuery, countByAnimeIdsQuery.this$0, arg_0));
        }

        public final String toString() {
            return "Episode.sq:countByAnimeIds";
        }

        private static final Unit execute$lambda$0(CountByAnimeIdsQuery this$0, EpisodeQueries this$1, SqlPreparedStatement $this$executeQuery) {
            Object object;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            int parameterIndex = 0;
            object = ((CountByAnimeIdsQuery)((Object)object)).anime_id;
            object = object.iterator();
            while (object.hasNext()) {
                Object e = object.next();
                int anime_id_ = ((Number)e).intValue();
                int n = parameterIndex;
                parameterIndex = n + 1;
                $this$executeQuery.bindLong(n, (Long)this$1.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)anime_id_));
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class CountByAnimeQuery<T>
    extends Query<T> {
        private final int anime_id;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public CountByAnimeQuery(EpisodeQueries this$0, int anime_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.anime_id = var2_2;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1474890141), "SELECT COUNT(*) FROM EpisodeEntity WHERE anime_id = ?", (Function1)var1_1, 1, arg_0 -> CountByAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:countByAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(EpisodeQueries this$0, CountByAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            EpisodeQueries episodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)episodeQueries.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)var1_1.anime_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$GetMaxIdAtUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "updated_at", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getUpdated_at", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class GetMaxIdAtUpdatedAtQuery<T>
    extends Query<T> {
        private final String updated_at;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public GetMaxIdAtUpdatedAtQuery(EpisodeQueries this$0, String updated_at, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.updated_at = var2_2;
        }

        private String getUpdated_at() {
            return this.updated_at;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1817323005), "SELECT MAX(id) FROM EpisodeEntity WHERE updated_at = ?", (Function1)var1_1, 1, arg_0 -> GetMaxIdAtUpdatedAtQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:getMaxIdAtUpdatedAt";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(GetMaxIdAtUpdatedAtQuery this$0, SqlPreparedStatement $this$executeQuery) {
            GetMaxIdAtUpdatedAtQuery getMaxIdAtUpdatedAtQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindString(0, getMaxIdAtUpdatedAtQuery.updated_at);
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeAndNumberQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "number", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByAnimeAndNumberQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int number;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByAnimeAndNumberQuery(EpisodeQueries this$0, int animeId, int number, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.number = var3_3;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getNumber() {
            return this.number;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(677400852), "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity WHERE anime_id = ? AND number = ? LIMIT 1", (Function1)var1_1, 2, arg_0 -> SelectByAnimeAndNumberQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectByAnimeAndNumber";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectByAnimeAndNumberQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            EpisodeQueries episodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            var2_2.bindLong(1, (Long)episodeQueries.EpisodeEntityAdapter.getNumberAdapter().encode((Object)var1_1.number));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeAndNumberWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "number", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByAnimeAndNumberWithAnimeQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int number;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByAnimeAndNumberWithAnimeQuery(EpisodeQueries this$0, int animeId, int number, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.number = var3_3;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getNumber() {
            return this.number;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            stringArray2[1] = "AnimeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1113010330), "SELECT e.id, e.number, e.anime_id, e.created_at, e.ad_rewarded, e.updated_at, a.name AS anime_name, a.poster AS anime_poster, a.banner AS anime_banner\nFROM EpisodeEntity e\nINNER JOIN AnimeEntity a ON a.id = e.anime_id\nWHERE e.anime_id = ? AND e.number = ?\nLIMIT 1", (Function1)var1_1, 2, arg_0 -> SelectByAnimeAndNumberWithAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectByAnimeAndNumberWithAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectByAnimeAndNumberWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            EpisodeQueries episodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            var2_2.bindLong(1, (Long)episodeQueries.EpisodeEntityAdapter.getNumberAdapter().encode((Object)var1_1.number));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByAnimeIdQuery<T>
    extends Query<T> {
        private final int anime_id;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByAnimeIdQuery(EpisodeQueries this$0, int anime_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.anime_id = var2_2;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1492110983), "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity WHERE anime_id = ? ORDER BY number DESC", (Function1)var1_1, 1, arg_0 -> SelectByAnimeIdQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectByAnimeId";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectByAnimeIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            EpisodeQueries episodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)episodeQueries.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)var1_1.anime_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdQuery<T>
    extends Query<T> {
        private final int id;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByIdQuery(EpisodeQueries this$0, int id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.id = var2_2;
        }

        private int getId() {
            return this.id;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-229723069), "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity WHERE id = ?", (Function1)var1_1, 1, arg_0 -> SelectByIdQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectById";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectByIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            EpisodeQueries episodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)episodeQueries.EpisodeEntityAdapter.getIdAdapter().encode((Object)var1_1.id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectLanguagesForEpisodeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectLanguagesForEpisodeQuery<T>
    extends Query<T> {
        private final int episode_id;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectLanguagesForEpisodeQuery(EpisodeQueries this$0, int episode_id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.episode_id = var2_2;
        }

        private int getEpisode_id() {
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
            stringArray[0] = "PlayerEntity";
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
            stringArray[0] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-781604132), "SELECT DISTINCT p.language FROM PlayerEntity p\nWHERE p.episode_id = ? ORDER BY p.language ASC", (Function1)var1_1, 1, arg_0 -> SelectLanguagesForEpisodeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectLanguagesForEpisode";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectLanguagesForEpisodeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            EpisodeQueries episodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)episodeQueries.PlayerEntityAdapter.getEpisode_idAdapter().encode((Object)var1_1.episode_id));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectNextQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "currentNumber", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getCurrentNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectNextQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int currentNumber;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectNextQuery(EpisodeQueries this$0, int animeId, int currentNumber, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.currentNumber = var3_3;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getCurrentNumber() {
            return this.currentNumber;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-229383324), "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity\nWHERE anime_id = ? AND number > ?\nORDER BY number ASC LIMIT 1", (Function1)var1_1, 2, arg_0 -> SelectNextQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectNext";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectNextQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            EpisodeQueries episodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            var2_2.bindLong(1, (Long)episodeQueries.EpisodeEntityAdapter.getNumberAdapter().encode((Object)var1_1.currentNumber));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectPreviousQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "currentNumber", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getCurrentNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectPreviousQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int currentNumber;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectPreviousQuery(EpisodeQueries this$0, int animeId, int currentNumber, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.currentNumber = var3_3;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getCurrentNumber() {
            return this.currentNumber;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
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
            stringArray[0] = "EpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1954575080), "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity\nWHERE anime_id = ? AND number < ?\nORDER BY number DESC LIMIT 1", (Function1)var1_1, 2, arg_0 -> SelectPreviousQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectPrevious";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectPreviousQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            EpisodeQueries episodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            var2_2.bindLong(1, (Long)episodeQueries.EpisodeEntityAdapter.getNumberAdapter().encode((Object)var1_1.currentNumber));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectRecentQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "value", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;JLkotlin/jvm/functions/Function1;)V", "getValue", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectRecentQuery<T>
    extends Query<T> {
        private final long value;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectRecentQuery(EpisodeQueries this$0, long value, Function1<? super SqlCursor, ? extends T> mapper) {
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
            stringArray[0] = "EpisodeEntity";
            stringArray2[1] = "PlayerEntity";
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
            stringArray[0] = "EpisodeEntity";
            stringArray2[1] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1280162164), "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity\nWHERE EXISTS (SELECT 1 FROM PlayerEntity WHERE episode_id = EpisodeEntity.id)\nORDER BY created_at DESC LIMIT ?", (Function1)var1_1, 1, arg_0 -> SelectRecentQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectRecent";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(SelectRecentQuery this$0, SqlPreparedStatement $this$executeQuery) {
            SelectRecentQuery selectRecentQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindLong(0, Long.valueOf(selectRecentQuery.value));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectRecentWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "value", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;JLkotlin/jvm/functions/Function1;)V", "getValue", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectRecentWithAnimeQuery<T>
    extends Query<T> {
        private final long value;
        private /* synthetic */ EpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectRecentWithAnimeQuery(EpisodeQueries this$0, long value, Function1<? super SqlCursor, ? extends T> mapper) {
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
            String[] stringArray = new String[3];
            String[] stringArray2 = stringArray;
            stringArray[0] = "EpisodeEntity";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "PlayerEntity";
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
            stringArray[0] = "EpisodeEntity";
            stringArray2[1] = "AnimeEntity";
            stringArray2[2] = "PlayerEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1378491870), "SELECT e.id, e.number, e.anime_id, e.created_at, e.ad_rewarded, e.updated_at, a.name AS anime_name, a.poster AS anime_poster, a.banner AS anime_banner\nFROM EpisodeEntity e\nINNER JOIN AnimeEntity a ON a.id = e.anime_id\nWHERE EXISTS (SELECT 1 FROM PlayerEntity WHERE episode_id = e.id)\n  AND (a.status = 1 OR e.id = (SELECT MAX(id) FROM EpisodeEntity WHERE anime_id = e.anime_id))\nORDER BY e.created_at DESC\nLIMIT ?", (Function1)var1_1, 1, arg_0 -> SelectRecentWithAnimeQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "Episode.sq:selectRecentWithAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(SelectRecentWithAnimeQuery this$0, SqlPreparedStatement $this$executeQuery) {
            SelectRecentWithAnimeQuery selectRecentWithAnimeQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindLong(0, Long.valueOf(selectRecentWithAnimeQuery.value));
            return Unit.INSTANCE;
        }
    }
}

