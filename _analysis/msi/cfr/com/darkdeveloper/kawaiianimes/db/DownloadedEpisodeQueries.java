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
 *  app.cash.sqldelight.db.SqlPreparedStatement
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function19
 *  kotlin.jvm.internal.Intrinsics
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
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\rGHIJKLMNOPQRSB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u00c7\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJ\u00cf\u0003\u0010)\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010*\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010*\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\f\u001a\u00020\rJ\u00c7\u0003\u0010,\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJ\u00bf\u0003\u0010-\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\f\u0010-\u001a\b\u0012\u0004\u0012\u00020(0\tJ\u00c7\u0003\u0010.\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJ\u00cf\u0003\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rJ\u00c7\u0003\u00100\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00102\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\u0013\u001a\u00020\u0010J,\u00101\u001a\b\u0012\u0004\u0012\u0002020\t2\u0006\u0010*\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u00df\u0003\u00104\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010*\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ,\u00104\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010*\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u0006\u0010\f\u001a\u00020\rJ\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u0006\u0010\f\u001a\u00020\rJ\u00c7\u0003\u00107\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJ\u00c7\u0003\u00108\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u00a6\u0003\u0010\u000e\u001a\u00a1\u0003\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r\u00a2\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJ\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f0\tJ\u00ae\u0001\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010$\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010\u00102\b\u0010&\u001a\u0004\u0018\u00010\u0010J\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u0010J\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u0010J,\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0010J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\b\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010J.\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\b\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010J0\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\b\u0010\"\u001a\u0004\u0018\u00010\u00102\u0006\u0010 \u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010J\u001e\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\b\u0010&\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010J\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bU\u0012\b\bV\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006T"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "DownloadedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;)V", "selectAll", "Lapp/cash/sqldelight/Query;", "T", "", "ownerUserId", "", "mapper", "Lkotlin/Function19;", "", "Lkotlin/ParameterName;", "name", "id", "anime_id", "anime_name", "anime_poster", "episode_number", "episode_id", "language", "server_name", "player_id", "download_status", "", "download_progress", "", "total_bytes", "downloaded_bytes", "local_path", "stream_url", "created_at", "completed_at", "last_error", "owner_user_id", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity;", "selectByAnime", "animeId", "selectWatchedDownloadIds", "selectActive", "selectActiveInternal", "selectCompleted", "selectById", "selectByIdInternal", "isEpisodeDownloaded", "", "episodeNumber", "selectEpisode", "countValid", "totalDownloadedBytes", "selectNextPaused", "selectNextQueued", "countUnowned", "insert", "Lapp/cash/sqldelight/db/QueryResult;", "claimLegacyDownloads", "updateStatus", "markQueued", "markDownloading", "updateProgress", "updateStreamUrl", "updateStreamSource", "markCompleted", "markFailed", "deleteById", "deleteByIdInternal", "SelectAllQuery", "SelectByAnimeQuery", "SelectWatchedDownloadIdsQuery", "SelectActiveQuery", "SelectCompletedQuery", "SelectByIdQuery", "SelectByIdInternalQuery", "IsEpisodeDownloadedQuery", "SelectEpisodeQuery", "CountValidQuery", "TotalDownloadedBytesQuery", "SelectNextPausedQuery", "SelectNextQueuedQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DownloadedEpisodeQueries
extends TransacterImpl {
    private final DownloadedEpisodeEntity.Adapter DownloadedEpisodeEntityAdapter;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public DownloadedEpisodeQueries(SqlDriver driver, DownloadedEpisodeEntity.Adapter DownloadedEpisodeEntityAdapter) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)DownloadedEpisodeEntityAdapter, (String)"DownloadedEpisodeEntityAdapter");
        super((SqlDriver)var1_1);
        this.DownloadedEpisodeEntityAdapter = var2_2;
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectAll(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectAllQuery(this, (int)var1_1, arg_0 -> DownloadedEpisodeQueries.selectAll$lambda$0((Function19)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<DownloadedEpisodeEntity> selectAll(int ownerUserId) {
        void var1_1;
        Function19 function19 = selectAll.2.INSTANCE;
        void var2_4 = var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectAllQuery(downloadedEpisodeQueries, (int)var2_4, arg_0 -> DownloadedEpisodeQueries.selectAll$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectByAnime(int animeId, int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByAnimeQuery(this, (int)var1_1, (int)var2_2, arg_0 -> DownloadedEpisodeQueries.selectByAnime$lambda$0((Function19)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<DownloadedEpisodeEntity> selectByAnime(int animeId, int ownerUserId) {
        void var1_1;
        void var2_3;
        Function19 function19 = selectByAnime.2.INSTANCE;
        void var3_5 = var2_3;
        var2_3 = var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectByAnimeQuery(downloadedEpisodeQueries, (int)var2_3, (int)var3_5, arg_0 -> DownloadedEpisodeQueries.selectByAnime$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<String> selectWatchedDownloadIds(int ownerUserId) {
        void var1_1;
        return new SelectWatchedDownloadIdsQuery(this, (int)var1_1, DownloadedEpisodeQueries::selectWatchedDownloadIds$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectActive(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectActiveQuery(this, (int)var1_1, arg_0 -> DownloadedEpisodeQueries.selectActive$lambda$0((Function19)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<DownloadedEpisodeEntity> selectActive(int ownerUserId) {
        void var1_1;
        Function19 function19 = selectActive.2.INSTANCE;
        void var2_4 = var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectActiveQuery(downloadedEpisodeQueries, (int)var2_4, arg_0 -> DownloadedEpisodeQueries.selectActive$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectActiveInternal(Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "DownloadedEpisodeEntity";
        return QueryKt.Query((int)2053762029, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"DownloadedEpisode.sq", (String)"selectActiveInternal", (String)"SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE download_status IN (0, 1, 5)\nORDER BY created_at ASC", arg_0 -> DownloadedEpisodeQueries.selectActiveInternal$lambda$0((Function19)var1_1, this, arg_0));
    }

    private Query<DownloadedEpisodeEntity> selectActiveInternal() {
        Function19 function19 = selectActiveInternal.2.INSTANCE;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "DownloadedEpisodeEntity";
        return QueryKt.Query((int)2053762029, (String[])stringArray2, (SqlDriver)downloadedEpisodeQueries.getDriver(), (String)"DownloadedEpisode.sq", (String)"selectActiveInternal", (String)"SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE download_status IN (0, 1, 5)\nORDER BY created_at ASC", arg_0 -> DownloadedEpisodeQueries.selectActiveInternal$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectCompleted(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectCompletedQuery(this, (int)var1_1, arg_0 -> DownloadedEpisodeQueries.selectCompleted$lambda$0((Function19)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<DownloadedEpisodeEntity> selectCompleted(int ownerUserId) {
        void var1_1;
        Function19 function19 = selectCompleted.2.INSTANCE;
        void var2_4 = var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectCompletedQuery(downloadedEpisodeQueries, (int)var2_4, arg_0 -> DownloadedEpisodeQueries.selectCompleted$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectById(String id, int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByIdQuery(this, (String)var1_1, (int)var2_2, arg_0 -> DownloadedEpisodeQueries.selectById$lambda$0((Function19)var3_3, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<DownloadedEpisodeEntity> selectById(String id, int ownerUserId) {
        DownloadedEpisodeQueries downloadedEpisodeQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Function19 function19 = selectById.2.INSTANCE;
        void var3_5 = var2_2;
        void var2_3 = downloadedEpisodeQueries;
        downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)var2_3, (String)"id");
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectByIdQuery(downloadedEpisodeQueries, (String)var2_3, (int)var3_5, arg_0 -> DownloadedEpisodeQueries.selectById$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectByIdInternal(String id, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectByIdInternalQuery(this, (String)var1_1, arg_0 -> DownloadedEpisodeQueries.selectByIdInternal$lambda$0((Function19)var2_2, this, arg_0));
    }

    public final Query<DownloadedEpisodeEntity> selectByIdInternal(String id) {
        DownloadedEpisodeQueries downloadedEpisodeQueries;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Function19 function19 = selectByIdInternal.2.INSTANCE;
        void var2_3 = downloadedEpisodeQueries;
        downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)var2_3, (String)"id");
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectByIdInternalQuery(downloadedEpisodeQueries, (String)var2_3, arg_0 -> DownloadedEpisodeQueries.selectByIdInternal$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Boolean> isEpisodeDownloaded(int animeId, int episodeNumber, int language, int ownerUserId) {
        void var3_3;
        void var2_2;
        void var1_1;
        return new IsEpisodeDownloadedQuery(this, (int)var1_1, (int)var2_2, (int)var3_3, ownerUserId, DownloadedEpisodeQueries::isEpisodeDownloaded$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectEpisode(int animeId, int episodeNumber, int language, int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectEpisodeQuery(this, (int)var1_1, (int)var2_2, (int)var3_3, ownerUserId, arg_0 -> DownloadedEpisodeQueries.selectEpisode$lambda$0(mapper, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<DownloadedEpisodeEntity> selectEpisode(int animeId, int episodeNumber, int language, int ownerUserId) {
        void var1_1;
        void var2_3;
        void var3_4;
        Function19 function19 = selectEpisode.2.INSTANCE;
        int n = ownerUserId;
        void var4_5 = var3_4;
        var3_4 = var2_3;
        var2_3 = var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectEpisodeQuery(downloadedEpisodeQueries, (int)var2_3, (int)var3_4, (int)var4_5, n, arg_0 -> DownloadedEpisodeQueries.selectEpisode$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> countValid(int ownerUserId) {
        void var1_1;
        return new CountValidQuery(this, (int)var1_1, DownloadedEpisodeQueries::countValid$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    public final Query<Long> totalDownloadedBytes(int ownerUserId) {
        void var1_1;
        return new TotalDownloadedBytesQuery(this, (int)var1_1, DownloadedEpisodeQueries::totalDownloadedBytes$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectNextPaused(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectNextPausedQuery(this, (int)var1_1, arg_0 -> DownloadedEpisodeQueries.selectNextPaused$lambda$0((Function19)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private Query<DownloadedEpisodeEntity> selectNextPaused(int ownerUserId) {
        void var1_1;
        Function19 function19 = selectNextPaused.2.INSTANCE;
        void var2_4 = var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectNextPausedQuery(downloadedEpisodeQueries, (int)var2_4, arg_0 -> DownloadedEpisodeQueries.selectNextPaused$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private <T> Query<T> selectNextQueued(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
        return new SelectNextQueuedQuery(this, (int)var1_1, arg_0 -> DownloadedEpisodeQueries.selectNextQueued$lambda$0((Function19)var2_2, this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public final Query<DownloadedEpisodeEntity> selectNextQueued(int ownerUserId) {
        void var1_1;
        Function19 function19 = selectNextQueued.2.INSTANCE;
        void var2_4 = var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this;
        Intrinsics.checkNotNullParameter((Object)function19, (String)"mapper");
        return new SelectNextQueuedQuery(downloadedEpisodeQueries, (int)var2_4, arg_0 -> DownloadedEpisodeQueries.selectNextQueued$lambda$0(function19, downloadedEpisodeQueries, arg_0));
    }

    public final Query<Long> countUnowned() {
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "DownloadedEpisodeEntity";
        return QueryKt.Query((int)-654130805, (String[])stringArray2, (SqlDriver)this.getDriver(), (String)"DownloadedEpisode.sq", (String)"countUnowned", (String)"SELECT COUNT(*) FROM DownloadedEpisodeEntity\nWHERE owner_user_id = 0", DownloadedEpisodeQueries::countUnowned$lambda$0);
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> insert(String id, int owner_user_id, int anime_id, String anime_name, String anime_poster, int episode_number, int episode_id, int language, String server_name, int player_id, int download_status, double download_progress, long total_bytes, long downloaded_bytes, String local_path, String stream_url, String created_at, String completed_at, String last_error) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        Intrinsics.checkNotNullParameter((Object)server_name, (String)"server_name");
        Intrinsics.checkNotNullParameter((Object)created_at, (String)"created_at");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1666984743), "INSERT OR REPLACE INTO DownloadedEpisodeEntity(\n    id, owner_user_id, anime_id, anime_name, anime_poster, episode_number, episode_id,\n    language, server_name, player_id, download_status, download_progress,\n    total_bytes, downloaded_bytes, local_path, stream_url, created_at, completed_at,\n    last_error\n) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", 19, arg_0 -> DownloadedEpisodeQueries.insert$lambda$0(id, this, (int)var2_2, (int)var3_3, anime_name, anime_poster, episode_number, episode_id, language, server_name, player_id, download_status, 0.0, 0L, 0L, null, stream_url, created_at, null, null, arg_0));
        this.notifyQueries(1666984743, DownloadedEpisodeQueries::insert$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> claimLegacyDownloads(int ownerUserId) {
        void var1_2;
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1591359692), "UPDATE DownloadedEpisodeEntity\nSET owner_user_id = ?\nWHERE owner_user_id = 0", 1, arg_0 -> DownloadedEpisodeQueries.claimLegacyDownloads$lambda$0(this, ownerUserId, arg_0));
        this.notifyQueries(-1591359692, DownloadedEpisodeQueries::claimLegacyDownloads$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> updateStatus(int download_status, String id) {
        void var1_2;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1486379017), "UPDATE DownloadedEpisodeEntity\nSET download_status = ?\nWHERE id = ?", 2, arg_0 -> DownloadedEpisodeQueries.updateStatus$lambda$0(this, download_status, (String)var2_3, arg_0));
        this.notifyQueries(1486379017, DownloadedEpisodeQueries::updateStatus$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> markQueued(String id) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1668124658), "UPDATE DownloadedEpisodeEntity\nSET download_status = 5, last_error = NULL\nWHERE id = ?", 1, arg_0 -> DownloadedEpisodeQueries.markQueued$lambda$0(id, arg_0));
        this.notifyQueries(-1668124658, DownloadedEpisodeQueries::markQueued$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> markDownloading(String id) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(2084578463), "UPDATE DownloadedEpisodeEntity\nSET download_status = 1, last_error = NULL\nWHERE id = ?", 1, arg_0 -> DownloadedEpisodeQueries.markDownloading$lambda$0(id, arg_0));
        this.notifyQueries(2084578463, DownloadedEpisodeQueries::markDownloading$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> updateProgress(double download_progress, long downloaded_bytes, long total_bytes, String id) {
        void var1_2;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(161325188), "UPDATE DownloadedEpisodeEntity\nSET download_progress = ?, downloaded_bytes = ?, total_bytes = ?\nWHERE id = ?", 4, arg_0 -> DownloadedEpisodeQueries.updateProgress$lambda$0(download_progress, (long)var3_3, total_bytes, id, arg_0));
        this.notifyQueries(161325188, DownloadedEpisodeQueries::updateProgress$lambda$1);
        return var1_2;
    }

    /*
     * WARNING - void declaration
     */
    private QueryResult<Long> updateStreamUrl(String stream_url, String id) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1359133272), "UPDATE DownloadedEpisodeEntity\nSET stream_url = ?\nWHERE id = ?", 2, arg_0 -> DownloadedEpisodeQueries.updateStreamUrl$lambda$0(stream_url, (String)var2_2, arg_0));
        this.notifyQueries(1359133272, DownloadedEpisodeQueries::updateStreamUrl$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> updateStreamSource(String stream_url, String server_name, int player_id, String id) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)server_name, (String)"server_name");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(1222958738), "UPDATE DownloadedEpisodeEntity\nSET stream_url = ?, server_name = ?, player_id = ?\nWHERE id = ?", 4, arg_0 -> DownloadedEpisodeQueries.updateStreamSource$lambda$0(stream_url, (String)var2_2, this, (int)var3_3, id, arg_0));
        this.notifyQueries(1222958738, DownloadedEpisodeQueries::updateStreamSource$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> markCompleted(String local_path, long total_bytes, String completed_at, String id) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1993914928), "UPDATE DownloadedEpisodeEntity\nSET download_status = 3, local_path = ?, total_bytes = ?,\n    download_progress = 1.0, completed_at = ?, last_error = NULL\nWHERE id = ?", 4, arg_0 -> DownloadedEpisodeQueries.markCompleted$lambda$0(local_path, (long)var2_2, completed_at, id, arg_0));
        this.notifyQueries(-1993914928, DownloadedEpisodeQueries::markCompleted$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> markFailed(String last_error, String id) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-2001405224), "UPDATE DownloadedEpisodeEntity\nSET download_status = 4, last_error = ?\nWHERE id = ?", 2, arg_0 -> DownloadedEpisodeQueries.markFailed$lambda$0(last_error, (String)var2_2, arg_0));
        this.notifyQueries(-2001405224, DownloadedEpisodeQueries::markFailed$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final QueryResult<Long> deleteById(String id, int ownerUserId) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-450164341), "DELETE FROM DownloadedEpisodeEntity\nWHERE id = ? AND owner_user_id = ?", 2, arg_0 -> DownloadedEpisodeQueries.deleteById$lambda$0(id, this, (int)var2_2, arg_0));
        this.notifyQueries(-450164341, DownloadedEpisodeQueries::deleteById$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private QueryResult<Long> deleteByIdInternal(String id) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        QueryResult result2 = this.getDriver().execute(Integer.valueOf(-1726711448), "DELETE FROM DownloadedEpisodeEntity\nWHERE id = ?", 1, arg_0 -> DownloadedEpisodeQueries.deleteByIdInternal$lambda$0(id, arg_0));
        this.notifyQueries(-1726711448, DownloadedEpisodeQueries::deleteByIdInternal$lambda$1);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectAll$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectByAnime$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    private static final String selectWatchedDownloadIds$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = sqlCursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectActive$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectActiveInternal$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectCompleted$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectById$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectByIdInternal$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    private static final boolean isEpisodeDownloaded$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Boolean bl = sqlCursor.getBoolean(0);
        Intrinsics.checkNotNull((Object)bl);
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectEpisode$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    private static final long countValid$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    private static final long totalDownloadedBytes$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectNextPaused$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    /*
     * WARNING - void declaration
     */
    private static final Object selectNextQueued$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Function19 function19;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNull((Object)string2);
        ColumnAdapter<Integer, Long> columnAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull((Object)l);
        Object object = columnAdapter.decode((Object)l);
        String string3 = cursor.getString(2);
        Intrinsics.checkNotNull((Object)string3);
        String string4 = cursor.getString(3);
        ColumnAdapter<Integer, Long> columnAdapter2 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull((Object)l2);
        Object object2 = columnAdapter2.decode((Object)l2);
        ColumnAdapter<Integer, Long> columnAdapter3 = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull((Object)l3);
        Object object3 = columnAdapter3.decode((Object)l3);
        ColumnAdapter<Integer, Long> columnAdapter4 = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull((Object)l4);
        Object object4 = columnAdapter4.decode((Object)l4);
        String string5 = cursor.getString(7);
        Intrinsics.checkNotNull((Object)string5);
        ColumnAdapter<Integer, Long> columnAdapter5 = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull((Object)l5);
        Object object5 = columnAdapter5.decode((Object)l5);
        ColumnAdapter<Integer, Long> columnAdapter6 = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull((Object)l6);
        Object object6 = columnAdapter6.decode((Object)l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull((Object)d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull((Object)l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull((Object)l8);
        String string6 = cursor.getString(13);
        String string7 = cursor.getString(14);
        String string8 = cursor.getString(15);
        Intrinsics.checkNotNull((Object)string8);
        String string9 = cursor.getString(16);
        String string10 = cursor.getString(17);
        ColumnAdapter<Integer, Long> columnAdapter7 = var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = var2_2.getLong(18);
        Intrinsics.checkNotNull((Object)l9);
        return function19.invoke((Object)string2, object, (Object)string3, (Object)string4, object2, object3, object4, (Object)string5, object5, object6, (Object)d, (Object)l7, (Object)l8, (Object)string6, (Object)string7, (Object)string8, (Object)string9, (Object)string10, columnAdapter7.decode((Object)l9));
    }

    private static final long countUnowned$lambda$0(SqlCursor cursor) {
        SqlCursor sqlCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Long l = sqlCursor.getLong(0);
        Intrinsics.checkNotNull((Object)l);
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit insert$lambda$0(String $id, DownloadedEpisodeQueries this$0, int $owner_user_id, int $anime_id, String $anime_name, String $anime_poster, int $episode_number, int $episode_id, int $language, String $server_name, int $player_id, int $download_status, double $download_progress, long $total_bytes, long $downloaded_bytes, String $local_path, String $stream_url, String $created_at, String $completed_at, String $last_error, SqlPreparedStatement $this$execute) {
        void var1_1;
        void var3_3;
        void var2_2;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        $this$execute.bindLong(1, (Long)this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)((int)var2_2)));
        $this$execute.bindLong(2, (Long)this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter().encode((Object)((int)var3_3)));
        $this$execute.bindString(3, $anime_name);
        $this$execute.bindString(4, $anime_poster);
        $this$execute.bindLong(5, (Long)this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter().encode((Object)$episode_number));
        $this$execute.bindLong(6, (Long)this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter().encode((Object)$episode_id));
        $this$execute.bindLong(7, (Long)this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter().encode((Object)$language));
        $this$execute.bindString(8, $server_name);
        $this$execute.bindLong(9, (Long)this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter().encode((Object)$player_id));
        $this$execute.bindLong(10, (Long)var1_1.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter().encode((Object)$download_status));
        $this$execute.bindDouble(11, Double.valueOf($download_progress));
        $this$execute.bindLong(12, Long.valueOf($total_bytes));
        $this$execute.bindLong(13, Long.valueOf($downloaded_bytes));
        $this$execute.bindString(14, $local_path);
        $this$execute.bindString(15, $stream_url);
        $this$execute.bindString(16, $created_at);
        $this$execute.bindString(17, $completed_at);
        $this$execute.bindString(18, $last_error);
        return Unit.INSTANCE;
    }

    private static final Unit insert$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit claimLegacyDownloads$lambda$0(DownloadedEpisodeQueries this$0, int $ownerUserId, SqlPreparedStatement $this$execute) {
        void var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)((int)var1_1)));
        return Unit.INSTANCE;
    }

    private static final Unit claimLegacyDownloads$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit updateStatus$lambda$0(DownloadedEpisodeQueries this$0, int $download_status, String $id, SqlPreparedStatement $this$execute) {
        void var2_2;
        void var3_3;
        void var1_1;
        DownloadedEpisodeQueries downloadedEpisodeQueries;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter().encode((Object)((int)var1_1)));
        var3_3.bindString(1, (String)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit updateStatus$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit markQueued$lambda$0(String $id, SqlPreparedStatement $this$execute) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var1_1.bindString(0, string2);
        return Unit.INSTANCE;
    }

    private static final Unit markQueued$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit markDownloading$lambda$0(String $id, SqlPreparedStatement $this$execute) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var1_1.bindString(0, string2);
        return Unit.INSTANCE;
    }

    private static final Unit markDownloading$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit updateProgress$lambda$0(double $download_progress, long $downloaded_bytes, long $total_bytes, String $id, SqlPreparedStatement $this$execute) {
        void var2_1;
        double d;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindDouble(0, Double.valueOf(d));
        $this$execute.bindLong(1, Long.valueOf((long)var2_1));
        $this$execute.bindLong(2, Long.valueOf($total_bytes));
        $this$execute.bindString(3, $id);
        return Unit.INSTANCE;
    }

    private static final Unit updateProgress$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit updateStreamUrl$lambda$0(String $stream_url, String $id, SqlPreparedStatement $this$execute) {
        void var1_1;
        void var2_2;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        var2_2.bindString(1, (String)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit updateStreamUrl$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit updateStreamSource$lambda$0(String $stream_url, String $server_name, DownloadedEpisodeQueries this$0, int $player_id, String $id, SqlPreparedStatement $this$execute) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        $this$execute.bindString(1, (String)var1_1);
        $this$execute.bindLong(2, (Long)var2_2.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter().encode((Object)((int)var3_3)));
        $this$execute.bindString(3, $id);
        return Unit.INSTANCE;
    }

    private static final Unit updateStreamSource$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit markCompleted$lambda$0(String $local_path, long $total_bytes, String $completed_at, String $id, SqlPreparedStatement $this$execute) {
        void var3_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        $this$execute.bindLong(1, Long.valueOf((long)var1_1));
        $this$execute.bindString(2, (String)var3_2);
        $this$execute.bindString(3, $id);
        return Unit.INSTANCE;
    }

    private static final Unit markCompleted$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit markFailed$lambda$0(String $last_error, String $id, SqlPreparedStatement $this$execute) {
        void var1_1;
        void var2_2;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        var2_2.bindString(1, (String)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit markFailed$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteById$lambda$0(String $id, DownloadedEpisodeQueries this$0, int $ownerUserId, SqlPreparedStatement $this$execute) {
        void var2_2;
        void var1_1;
        void var3_3;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        $this$execute.bindString(0, string2);
        var3_3.bindLong(1, (Long)var1_1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)((int)var2_2)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteById$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit deleteByIdInternal$lambda$0(String $id, SqlPreparedStatement $this$execute) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$execute, (String)"$this$execute");
        var1_1.bindString(0, string2);
        return Unit.INSTANCE;
    }

    private static final Unit deleteByIdInternal$lambda$1(Function1 emit2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)emit2, (String)"emit");
        function1.invoke((Object)"DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$CountValidQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class CountValidQuery<T>
    extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public CountValidQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.ownerUserId = var2_2;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1036722587), "SELECT COUNT(*) FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ? AND download_status != 4", (Function1)var1_1, 1, arg_0 -> CountValidQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:countValid";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, CountValidQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B;\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n\u00a2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0001\u0010\u001a2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u00190\nH\u0016J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$IsEpisodeDownloadedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "episodeNumber", "language", "ownerUserId", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;IIIILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getEpisodeNumber", "getLanguage", "getOwnerUserId", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsEpisodeDownloadedQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int episodeNumber;
        private final int language;
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public IsEpisodeDownloadedQuery(DownloadedEpisodeQueries this$0, int animeId, int episodeNumber, int language, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.episodeNumber = var3_3;
            this.language = language;
            this.ownerUserId = ownerUserId;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getEpisodeNumber() {
            return this.episodeNumber;
        }

        private int getLanguage() {
            return this.language;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1248160310), "SELECT COUNT(*) > 0\nFROM DownloadedEpisodeEntity\nWHERE anime_id = ? AND episode_number = ? AND language = ?\nAND owner_user_id = ?\nAND download_status != 4", (Function1)var1_1, 4, arg_0 -> IsEpisodeDownloadedQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:isEpisodeDownloaded";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, IsEpisodeDownloadedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            $this$executeQuery.bindLong(1, (Long)this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter().encode((Object)this$1.episodeNumber));
            $this$executeQuery.bindLong(2, (Long)this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter().encode((Object)this$1.language));
            var2_2.bindLong(3, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectActiveQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectActiveQuery<T>
    extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectActiveQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.ownerUserId = var2_2;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-357969648), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ?\nAND download_status IN (0, 1, 5)  -- PENDING, DOWNLOADING, QUEUED\nORDER BY created_at ASC", (Function1)var1_1, 1, arg_0 -> SelectActiveQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectActive";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectActiveQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectAllQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectAllQuery<T>
    extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectAllQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.ownerUserId = var2_2;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1399157719), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ?\nORDER BY created_at DESC", (Function1)var1_1, 1, arg_0 -> SelectAllQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectAll";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectAllQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "ownerUserId", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getOwnerUserId", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByAnimeQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByAnimeQuery(DownloadedEpisodeQueries this$0, int animeId, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.ownerUserId = var3_3;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1036742253), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE anime_id = ? AND owner_user_id = ?\nORDER BY episode_number ASC", (Function1)var1_1, 2, arg_0 -> SelectByAnimeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectByAnime";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectByAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            var2_2.bindLong(1, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByIdInternalQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdInternalQuery<T>
    extends Query<T> {
        private final String id;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByIdInternalQuery(DownloadedEpisodeQueries this$0, String id, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.id = var2_2;
        }

        private String getId() {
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
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(395556665), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE id = ?", (Function1)var1_1, 1, arg_0 -> SelectByIdInternalQuery.execute$lambda$0(this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectByIdInternal";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(SelectByIdInternalQuery this$0, SqlPreparedStatement $this$executeQuery) {
            SelectByIdInternalQuery selectByIdInternalQuery;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var1_1.bindString(0, selectByIdInternalQuery.id);
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0001\u0010\u00182\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00170\tH\u0016J\n\u0010\u0019\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdQuery<T>
    extends Query<T> {
        private final String id;
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectByIdQuery(DownloadedEpisodeQueries this$0, String id, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.id = var2_2;
            this.ownerUserId = var3_3;
        }

        private String getId() {
            return this.id;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            SelectByIdQuery selectByIdQuery = this;
            return this.this$0.getDriver().executeQuery(Integer.valueOf(424257628), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE id = ? AND owner_user_id = ?", (Function1)var1_1, 2, arg_0 -> SelectByIdQuery.execute$lambda$0(selectByIdQuery, selectByIdQuery.this$0, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectById";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(SelectByIdQuery this$0, DownloadedEpisodeQueries this$1, SqlPreparedStatement $this$executeQuery) {
            SelectByIdQuery selectByIdQuery;
            void var1_1;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindString(0, this$0.id);
            var2_2.bindLong(1, (Long)((DownloadedEpisodeQueries)var1_1).DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)selectByIdQuery.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectCompletedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectCompletedQuery<T>
    extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectCompletedQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.ownerUserId = var2_2;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(-1477316607), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ?\nAND download_status = 3  -- COMPLETED\nORDER BY completed_at DESC", (Function1)var1_1, 1, arg_0 -> SelectCompletedQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectCompleted";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectCompletedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B;\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n\u00a2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0001\u0010\u001a2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u00190\nH\u0016J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectEpisodeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "episodeNumber", "language", "ownerUserId", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;IIIILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getEpisodeNumber", "getLanguage", "getOwnerUserId", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectEpisodeQuery<T>
    extends Query<T> {
        private final int animeId;
        private final int episodeNumber;
        private final int language;
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectEpisodeQuery(DownloadedEpisodeQueries this$0, int animeId, int episodeNumber, int language, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super(mapper);
            this.animeId = var2_2;
            this.episodeNumber = var3_3;
            this.language = language;
            this.ownerUserId = ownerUserId;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getEpisodeNumber() {
            return this.episodeNumber;
        }

        private int getLanguage() {
            return this.language;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(1405201713), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE anime_id = ? AND episode_number = ? AND language = ?\nAND owner_user_id = ?\nLIMIT 1", (Function1)var1_1, 4, arg_0 -> SelectEpisodeQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectEpisode";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectEpisodeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long)this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter().encode((Object)this$1.animeId));
            $this$executeQuery.bindLong(1, (Long)this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter().encode((Object)this$1.episodeNumber));
            $this$executeQuery.bindLong(2, (Long)this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter().encode((Object)this$1.language));
            var2_2.bindLong(3, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectNextPausedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectNextPausedQuery<T>
    extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectNextPausedQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.ownerUserId = var2_2;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(621677323), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ? AND download_status = 2  -- PAUSED\nORDER BY created_at ASC\nLIMIT 1", (Function1)var1_1, 1, arg_0 -> SelectNextPausedQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectNextPaused";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectNextPausedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectNextQueuedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectNextQueuedQuery<T>
    extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectNextQueuedQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.ownerUserId = var2_2;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(668302160), "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ? AND download_status = 5  -- QUEUED\nORDER BY created_at ASC\nLIMIT 1", (Function1)var1_1, 1, arg_0 -> SelectNextQueuedQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectNextQueued";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectNextQueuedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectWatchedDownloadIdsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchedDownloadIdsQuery<T>
    extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public SelectWatchedDownloadIdsQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.ownerUserId = var2_2;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[2];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
            stringArray2[1] = "WatchProgressEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            stringArray2[1] = "WatchProgressEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(3559820), "SELECT d.id FROM DownloadedEpisodeEntity d\nINNER JOIN WatchProgressEntity p ON p.episode_id = d.episode_id AND p.user_id = d.owner_user_id\nWHERE d.owner_user_id = ? AND d.download_status = 3 AND d.episode_id > 0\nAND (p.completed = 1 OR (p.duration_ms > 0 AND p.position_ms * 10 >= p.duration_ms * 9))", (Function1)var1_1, 1, arg_0 -> SelectWatchedDownloadIdsQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectWatchedDownloadIds";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectWatchedDownloadIdsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$TotalDownloadedBytesQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class TotalDownloadedBytesQuery<T>
    extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /*
         * WARNING - void declaration
         */
        public TotalDownloadedBytesQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> mapper) {
            void var2_2;
            void var3_3;
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            this.this$0 = var1_1;
            super((Function1)var3_3);
            this.ownerUserId = var2_2;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        /*
         * WARNING - void declaration
         */
        public final void addListener(Query.Listener listener2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)listener2, (String)"listener");
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "DownloadedEpisodeEntity";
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
            stringArray[0] = "DownloadedEpisodeEntity";
            this.this$0.getDriver().removeListener(stringArray2, (Query.Listener)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            void var1_1;
            Intrinsics.checkNotNullParameter(mapper, (String)"mapper");
            return this.this$0.getDriver().executeQuery(Integer.valueOf(646928782), "SELECT COALESCE(SUM(total_bytes), 0)\nFROM DownloadedEpisodeEntity\nWHERE owner_user_id = ? AND download_status = 3", (Function1)var1_1, 1, arg_0 -> TotalDownloadedBytesQuery.execute$lambda$0(this.this$0, this, arg_0));
        }

        public final String toString() {
            return "DownloadedEpisode.sq:totalDownloadedBytes";
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, TotalDownloadedBytesQuery this$1, SqlPreparedStatement $this$executeQuery) {
            void var1_1;
            DownloadedEpisodeQueries downloadedEpisodeQueries;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)$this$executeQuery, (String)"$this$executeQuery");
            var2_2.bindLong(0, (Long)downloadedEpisodeQueries.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode((Object)var1_1.ownerUserId));
            return Unit.INSTANCE;
        }
    }
}

