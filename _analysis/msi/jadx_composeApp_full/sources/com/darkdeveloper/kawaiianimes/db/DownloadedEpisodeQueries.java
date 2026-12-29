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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\rGHIJKLMNOPQRSB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JÇ\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJÏ\u0003\u0010)\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010*\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010*\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\f\u001a\u00020\rJÇ\u0003\u0010,\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJ¿\u0003\u0010-\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\f\u0010-\u001a\b\u0012\u0004\u0012\u00020(0\tJÇ\u0003\u0010.\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJÏ\u0003\u0010/\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rJÇ\u0003\u00100\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00102¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\u0013\u001a\u00020\u0010J,\u00101\u001a\b\u0012\u0004\u0012\u0002020\t2\u0006\u0010*\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJß\u0003\u00104\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010*\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ,\u00104\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010*\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u0006\u0010\f\u001a\u00020\rJ\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u0006\u0010\f\u001a\u00020\rJÇ\u0003\u00107\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJÇ\u0003\u00108\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2¦\u0003\u0010\u000e\u001a¡\u0003\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b($\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H\n0\u000fJ\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\f\u001a\u00020\rJ\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f0\tJ®\u0001\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010$\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010\u00102\b\u0010&\u001a\u0004\u0018\u00010\u0010J\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u0010J\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u0010J,\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0010J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\b\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010J.\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\b\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010J0\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\b\u0010\"\u001a\u0004\u0018\u00010\u00102\u0006\u0010 \u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010J\u001e\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\b\u0010&\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010J\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0013\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bU\u0012\b\bV\u0012\u0004\b\u0003\u0010\u0000¨\u0006T"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "DownloadedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;)V", "selectAll", "Lapp/cash/sqldelight/Query;", "T", "", "ownerUserId", "", "mapper", "Lkotlin/Function19;", "", "Lkotlin/ParameterName;", "name", "id", "anime_id", "anime_name", "anime_poster", "episode_number", "episode_id", "language", "server_name", "player_id", "download_status", "", "download_progress", "", "total_bytes", "downloaded_bytes", "local_path", "stream_url", "created_at", "completed_at", "last_error", "owner_user_id", "Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity;", "selectByAnime", "animeId", "selectWatchedDownloadIds", "selectActive", "selectActiveInternal", "selectCompleted", "selectById", "selectByIdInternal", "isEpisodeDownloaded", "", "episodeNumber", "selectEpisode", "countValid", "totalDownloadedBytes", "selectNextPaused", "selectNextQueued", "countUnowned", "insert", "Lapp/cash/sqldelight/db/QueryResult;", "claimLegacyDownloads", "updateStatus", "markQueued", "markDownloading", "updateProgress", "updateStreamUrl", "updateStreamSource", "markCompleted", "markFailed", "deleteById", "deleteByIdInternal", "SelectAllQuery", "SelectByAnimeQuery", "SelectWatchedDownloadIdsQuery", "SelectActiveQuery", "SelectCompletedQuery", "SelectByIdQuery", "SelectByIdInternalQuery", "IsEpisodeDownloadedQuery", "SelectEpisodeQuery", "CountValidQuery", "TotalDownloadedBytesQuery", "SelectNextPausedQuery", "SelectNextQueuedQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DownloadedEpisodeQueries extends TransacterImpl {
    private final DownloadedEpisodeEntity.Adapter DownloadedEpisodeEntityAdapter;

    @JvmField
    private static int $stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedEpisodeQueries(SqlDriver driver, DownloadedEpisodeEntity.Adapter DownloadedEpisodeEntityAdapter) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(DownloadedEpisodeEntityAdapter, "DownloadedEpisodeEntityAdapter");
        this.DownloadedEpisodeEntityAdapter = DownloadedEpisodeEntityAdapter;
    }

    private <T> Query<T> selectAll(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectAllQuery(this, ownerUserId, (v2) -> {
            return selectAll$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectAll$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectAll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectAll$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03132 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03132 INSTANCE = new C03132();

        C03132() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    private <T> Query<T> selectByAnime(int animeId, int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByAnimeQuery(this, animeId, ownerUserId, (v2) -> {
            return selectByAnime$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectByAnime$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectByAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectByAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03142 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03142 INSTANCE = new C03142();

        C03142() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    public final Query<String> selectWatchedDownloadIds(int ownerUserId) {
        return new SelectWatchedDownloadIdsQuery(this, ownerUserId, DownloadedEpisodeQueries::selectWatchedDownloadIds$lambda$0);
    }

    private static final String selectWatchedDownloadIds$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        return string;
    }

    private <T> Query<T> selectActive(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectActiveQuery(this, ownerUserId, (v2) -> {
            return selectActive$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectActive$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectActive$2, reason: invalid class name */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectActive$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    private <T> Query<T> selectActiveInternal(Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return QueryKt.Query(2053762029, new String[]{"DownloadedEpisodeEntity"}, getDriver(), "DownloadedEpisode.sq", "selectActiveInternal", "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE download_status IN (0, 1, 5)\nORDER BY created_at ASC", (v2) -> {
            return selectActiveInternal$lambda$0(r6, r7, v2);
        });
    }

    private static final Object selectActiveInternal$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectActiveInternal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectActiveInternal$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03122 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03122 INSTANCE = new C03122();

        C03122() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    private <T> Query<T> selectCompleted(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectCompletedQuery(this, ownerUserId, (v2) -> {
            return selectCompleted$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectCompleted$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectCompleted$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectCompleted$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03172 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03172 INSTANCE = new C03172();

        C03172() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    private <T> Query<T> selectById(String id, int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByIdQuery(this, id, ownerUserId, (v2) -> {
            return selectById$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectById$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectById$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectById$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03152 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03152 INSTANCE = new C03152();

        C03152() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    private <T> Query<T> selectByIdInternal(String id, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByIdInternalQuery(this, id, (v2) -> {
            return selectByIdInternal$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectByIdInternal$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectByIdInternal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectByIdInternal$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03162 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03162 INSTANCE = new C03162();

        C03162() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    public final Query<Boolean> isEpisodeDownloaded(int animeId, int episodeNumber, int language, int ownerUserId) {
        return new IsEpisodeDownloadedQuery(this, animeId, episodeNumber, language, ownerUserId, DownloadedEpisodeQueries::isEpisodeDownloaded$lambda$0);
    }

    private static final boolean isEpisodeDownloaded$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Boolean bool = cursor.getBoolean(0);
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    private <T> Query<T> selectEpisode(int animeId, int episodeNumber, int language, int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectEpisodeQuery(this, animeId, episodeNumber, language, ownerUserId, (v2) -> {
            return selectEpisode$lambda$0(r7, r8, v2);
        });
    }

    private static final Object selectEpisode$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03182 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03182 INSTANCE = new C03182();

        C03182() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    public final Query<Long> countValid(int ownerUserId) {
        return new CountValidQuery(this, ownerUserId, DownloadedEpisodeQueries::countValid$lambda$0);
    }

    private static final long countValid$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final Query<Long> totalDownloadedBytes(int ownerUserId) {
        return new TotalDownloadedBytesQuery(this, ownerUserId, DownloadedEpisodeQueries::totalDownloadedBytes$lambda$0);
    }

    private static final long totalDownloadedBytes$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    private <T> Query<T> selectNextPaused(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectNextPausedQuery(this, ownerUserId, (v2) -> {
            return selectNextPaused$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectNextPaused$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectNextPaused$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectNextPaused$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03192 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03192 INSTANCE = new C03192();

        C03192() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    private <T> Query<T> selectNextQueued(int ownerUserId, Function19<? super String, ? super Integer, ? super String, ? super String, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Integer, ? super Integer, ? super Double, ? super Long, ? super Long, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectNextQueuedQuery(this, ownerUserId, (v2) -> {
            return selectNextQueued$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectNextQueued$lambda$0(Function19 $mapper, DownloadedEpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(1);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter();
        Long l2 = cursor.getLong(4);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = episode_numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l3 = cursor.getLong(5);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> languageAdapter = this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter();
        Long l4 = cursor.getLong(6);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = languageAdapter.decode(l4);
        String string4 = cursor.getString(7);
        Intrinsics.checkNotNull(string4);
        ColumnAdapter<Integer, Long> player_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter();
        Long l5 = cursor.getLong(8);
        Intrinsics.checkNotNull(l5);
        Object objDecode5 = player_idAdapter.decode(l5);
        ColumnAdapter<Integer, Long> download_statusAdapter = this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter();
        Long l6 = cursor.getLong(9);
        Intrinsics.checkNotNull(l6);
        Object objDecode6 = download_statusAdapter.decode(l6);
        Double d = cursor.getDouble(10);
        Intrinsics.checkNotNull(d);
        Long l7 = cursor.getLong(11);
        Intrinsics.checkNotNull(l7);
        Long l8 = cursor.getLong(12);
        Intrinsics.checkNotNull(l8);
        String string5 = cursor.getString(13);
        String string6 = cursor.getString(14);
        String string7 = cursor.getString(15);
        Intrinsics.checkNotNull(string7);
        String string8 = cursor.getString(16);
        String string9 = cursor.getString(17);
        ColumnAdapter<Integer, Long> owner_user_idAdapter = this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter();
        Long l9 = cursor.getLong(18);
        Intrinsics.checkNotNull(l9);
        return $mapper.invoke(string, objDecode, string2, string3, objDecode2, objDecode3, objDecode4, string4, objDecode5, objDecode6, d, l7, l8, string5, string6, string7, string8, string9, owner_user_idAdapter.decode(l9));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries$selectNextQueued$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$selectNextQueued$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03202 extends FunctionReferenceImpl implements Function19<String, Integer, String, String, Integer, Integer, Integer, String, Integer, Integer, Double, Long, Long, String, String, String, String, String, Integer, DownloadedEpisodeEntity> {
        public static final C03202 INSTANCE = new C03202();

        C03202() {
            super(19, DownloadedEpisodeEntity.class, "<init>", "<init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", 0);
        }

        private static DownloadedEpisodeEntity invoke(String p0, int p1, String p2, String p3, int p4, int p5, int p6, String p7, int p8, int p9, double p10, long p11, long p12, String p13, String p14, String p15, String p16, String p17, int p18) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p2, "p2");
            Intrinsics.checkNotNullParameter(p7, "p7");
            Intrinsics.checkNotNullParameter(p15, "p15");
            return new DownloadedEpisodeEntity(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19) {
            String str = (String) p1;
            String str2 = (String) p3;
            String str3 = (String) p8;
            String str4 = (String) p16;
            int iIntValue = ((Number) p19).intValue();
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(str2, "p2");
            Intrinsics.checkNotNullParameter(str3, "p7");
            Intrinsics.checkNotNullParameter(str4, "p15");
            return new DownloadedEpisodeEntity(str, ((Number) p2).intValue(), str2, (String) p4, ((Number) p5).intValue(), ((Number) p6).intValue(), ((Number) p7).intValue(), str3, ((Number) p9).intValue(), ((Number) p10).intValue(), ((Number) p11).doubleValue(), ((Number) p12).longValue(), ((Number) p13).longValue(), (String) p14, (String) p15, str4, (String) p17, (String) p18, iIntValue);
        }
    }

    public final Query<Long> countUnowned() {
        return QueryKt.Query(-654130805, new String[]{"DownloadedEpisodeEntity"}, getDriver(), "DownloadedEpisode.sq", "countUnowned", "SELECT COUNT(*) FROM DownloadedEpisodeEntity\nWHERE owner_user_id = 0", DownloadedEpisodeQueries::countUnowned$lambda$0);
    }

    private static final long countUnowned$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final QueryResult<Long> insert(String id, int owner_user_id, int anime_id, String anime_name, String anime_poster, int episode_number, int episode_id, int language, String server_name, int player_id, int download_status, double download_progress, long total_bytes, long downloaded_bytes, String local_path, String stream_url, String created_at, String completed_at, String last_error) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        Intrinsics.checkNotNullParameter(server_name, "server_name");
        Intrinsics.checkNotNullParameter(created_at, "created_at");
        double d = 0.0d;
        long j = 0;
        long j2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        QueryResult<Long> queryResultExecute = getDriver().execute(1666984743, "INSERT OR REPLACE INTO DownloadedEpisodeEntity(\n    id, owner_user_id, anime_id, anime_name, anime_poster, episode_number, episode_id,\n    language, server_name, player_id, download_status, download_progress,\n    total_bytes, downloaded_bytes, local_path, stream_url, created_at, completed_at,\n    last_error\n) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", 19, (v20) -> {
            return insert$lambda$0(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, v20);
        });
        notifyQueries(1666984743, DownloadedEpisodeQueries::insert$lambda$1);
        return queryResultExecute;
    }

    private static final Unit insert$lambda$0(String $id, DownloadedEpisodeQueries this$0, int $owner_user_id, int $anime_id, String $anime_name, String $anime_poster, int $episode_number, int $episode_id, int $language, String $server_name, int $player_id, int $download_status, double $download_progress, long $total_bytes, long $downloaded_bytes, String $local_path, String $stream_url, String $created_at, String $completed_at, String $last_error, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $id);
        $this$execute.bindLong(1, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf($owner_user_id)));
        $this$execute.bindLong(2, (Long) this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindString(3, $anime_name);
        $this$execute.bindString(4, $anime_poster);
        $this$execute.bindLong(5, (Long) this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter().encode(Integer.valueOf($episode_number)));
        $this$execute.bindLong(6, (Long) this$0.DownloadedEpisodeEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf($episode_id)));
        $this$execute.bindLong(7, (Long) this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter().encode(Integer.valueOf($language)));
        $this$execute.bindString(8, $server_name);
        $this$execute.bindLong(9, (Long) this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter().encode(Integer.valueOf($player_id)));
        $this$execute.bindLong(10, (Long) this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter().encode(Integer.valueOf($download_status)));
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

    private static final Unit insert$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> claimLegacyDownloads(int ownerUserId) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-1591359692, "UPDATE DownloadedEpisodeEntity\nSET owner_user_id = ?\nWHERE owner_user_id = 0", 1, (v2) -> {
            return claimLegacyDownloads$lambda$0(r4, r5, v2);
        });
        notifyQueries(-1591359692, DownloadedEpisodeQueries::claimLegacyDownloads$lambda$1);
        return queryResultExecute;
    }

    private static final Unit claimLegacyDownloads$lambda$0(DownloadedEpisodeQueries this$0, int $ownerUserId, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf($ownerUserId)));
        return Unit.INSTANCE;
    }

    private static final Unit claimLegacyDownloads$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> updateStatus(int download_status, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(1486379017, "UPDATE DownloadedEpisodeEntity\nSET download_status = ?\nWHERE id = ?", 2, (v3) -> {
            return updateStatus$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(1486379017, DownloadedEpisodeQueries::updateStatus$lambda$1);
        return queryResultExecute;
    }

    private static final Unit updateStatus$lambda$0(DownloadedEpisodeQueries this$0, int $download_status, String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getDownload_statusAdapter().encode(Integer.valueOf($download_status)));
        $this$execute.bindString(1, $id);
        return Unit.INSTANCE;
    }

    private static final Unit updateStatus$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> markQueued(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1668124658, "UPDATE DownloadedEpisodeEntity\nSET download_status = 5, last_error = NULL\nWHERE id = ?", 1, (v1) -> {
            return markQueued$lambda$0(r4, v1);
        });
        notifyQueries(-1668124658, DownloadedEpisodeQueries::markQueued$lambda$1);
        return queryResultExecute;
    }

    private static final Unit markQueued$lambda$0(String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $id);
        return Unit.INSTANCE;
    }

    private static final Unit markQueued$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> markDownloading(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(2084578463, "UPDATE DownloadedEpisodeEntity\nSET download_status = 1, last_error = NULL\nWHERE id = ?", 1, (v1) -> {
            return markDownloading$lambda$0(r4, v1);
        });
        notifyQueries(2084578463, DownloadedEpisodeQueries::markDownloading$lambda$1);
        return queryResultExecute;
    }

    private static final Unit markDownloading$lambda$0(String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $id);
        return Unit.INSTANCE;
    }

    private static final Unit markDownloading$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> updateProgress(double download_progress, long downloaded_bytes, long total_bytes, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(161325188, "UPDATE DownloadedEpisodeEntity\nSET download_progress = ?, downloaded_bytes = ?, total_bytes = ?\nWHERE id = ?", 4, (v4) -> {
            return updateProgress$lambda$0(r4, r5, r6, r7, v4);
        });
        notifyQueries(161325188, DownloadedEpisodeQueries::updateProgress$lambda$1);
        return queryResultExecute;
    }

    private static final Unit updateProgress$lambda$0(double $download_progress, long $downloaded_bytes, long $total_bytes, String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindDouble(0, Double.valueOf($download_progress));
        $this$execute.bindLong(1, Long.valueOf($downloaded_bytes));
        $this$execute.bindLong(2, Long.valueOf($total_bytes));
        $this$execute.bindString(3, $id);
        return Unit.INSTANCE;
    }

    private static final Unit updateProgress$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    private QueryResult<Long> updateStreamUrl(String stream_url, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(1359133272, "UPDATE DownloadedEpisodeEntity\nSET stream_url = ?\nWHERE id = ?", 2, (v2) -> {
            return updateStreamUrl$lambda$0(r4, r5, v2);
        });
        notifyQueries(1359133272, DownloadedEpisodeQueries::updateStreamUrl$lambda$1);
        return queryResultExecute;
    }

    private static final Unit updateStreamUrl$lambda$0(String $stream_url, String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $stream_url);
        $this$execute.bindString(1, $id);
        return Unit.INSTANCE;
    }

    private static final Unit updateStreamUrl$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> updateStreamSource(String stream_url, String server_name, int player_id, String id) {
        Intrinsics.checkNotNullParameter(server_name, "server_name");
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(1222958738, "UPDATE DownloadedEpisodeEntity\nSET stream_url = ?, server_name = ?, player_id = ?\nWHERE id = ?", 4, (v5) -> {
            return updateStreamSource$lambda$0(r4, r5, r6, r7, r8, v5);
        });
        notifyQueries(1222958738, DownloadedEpisodeQueries::updateStreamSource$lambda$1);
        return queryResultExecute;
    }

    private static final Unit updateStreamSource$lambda$0(String $stream_url, String $server_name, DownloadedEpisodeQueries this$0, int $player_id, String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $stream_url);
        $this$execute.bindString(1, $server_name);
        $this$execute.bindLong(2, (Long) this$0.DownloadedEpisodeEntityAdapter.getPlayer_idAdapter().encode(Integer.valueOf($player_id)));
        $this$execute.bindString(3, $id);
        return Unit.INSTANCE;
    }

    private static final Unit updateStreamSource$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> markCompleted(String local_path, long total_bytes, String completed_at, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1993914928, "UPDATE DownloadedEpisodeEntity\nSET download_status = 3, local_path = ?, total_bytes = ?,\n    download_progress = 1.0, completed_at = ?, last_error = NULL\nWHERE id = ?", 4, (v4) -> {
            return markCompleted$lambda$0(r4, r5, r6, r7, v4);
        });
        notifyQueries(-1993914928, DownloadedEpisodeQueries::markCompleted$lambda$1);
        return queryResultExecute;
    }

    private static final Unit markCompleted$lambda$0(String $local_path, long $total_bytes, String $completed_at, String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $local_path);
        $this$execute.bindLong(1, Long.valueOf($total_bytes));
        $this$execute.bindString(2, $completed_at);
        $this$execute.bindString(3, $id);
        return Unit.INSTANCE;
    }

    private static final Unit markCompleted$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> markFailed(String last_error, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(-2001405224, "UPDATE DownloadedEpisodeEntity\nSET download_status = 4, last_error = ?\nWHERE id = ?", 2, (v2) -> {
            return markFailed$lambda$0(r4, r5, v2);
        });
        notifyQueries(-2001405224, DownloadedEpisodeQueries::markFailed$lambda$1);
        return queryResultExecute;
    }

    private static final Unit markFailed$lambda$0(String $last_error, String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $last_error);
        $this$execute.bindString(1, $id);
        return Unit.INSTANCE;
    }

    private static final Unit markFailed$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteById(String id, int ownerUserId) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(-450164341, "DELETE FROM DownloadedEpisodeEntity\nWHERE id = ? AND owner_user_id = ?", 2, (v3) -> {
            return deleteById$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(-450164341, DownloadedEpisodeQueries::deleteById$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteById$lambda$0(String $id, DownloadedEpisodeQueries this$0, int $ownerUserId, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $id);
        $this$execute.bindLong(1, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf($ownerUserId)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteById$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    private QueryResult<Long> deleteByIdInternal(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1726711448, "DELETE FROM DownloadedEpisodeEntity\nWHERE id = ?", 1, (v1) -> {
            return deleteByIdInternal$lambda$0(r4, v1);
        });
        notifyQueries(-1726711448, DownloadedEpisodeQueries::deleteByIdInternal$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteByIdInternal$lambda$0(String $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindString(0, $id);
        return Unit.INSTANCE;
    }

    private static final Unit deleteByIdInternal$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("DownloadedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectAllQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectAllQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectAllQuery<T> extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectAllQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerUserId = ownerUserId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(1399157719, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ?\nORDER BY created_at DESC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectAllQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectAll";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "ownerUserId", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getOwnerUserId", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByAnimeQuery<T> extends Query<T> {
        private final int animeId;
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByAnimeQuery(DownloadedEpisodeQueries this$0, int animeId, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.ownerUserId = ownerUserId;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(-1036742253, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE anime_id = ? AND owner_user_id = ?\nORDER BY episode_number ASC", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectByAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectByAnime";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectWatchedDownloadIdsQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectWatchedDownloadIdsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchedDownloadIdsQuery<T> extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectWatchedDownloadIdsQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerUserId = ownerUserId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity", "WatchProgressEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity", "WatchProgressEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(3559820, "SELECT d.id FROM DownloadedEpisodeEntity d\nINNER JOIN WatchProgressEntity p ON p.episode_id = d.episode_id AND p.user_id = d.owner_user_id\nWHERE d.owner_user_id = ? AND d.download_status = 3 AND d.episode_id > 0\nAND (p.completed = 1 OR (p.duration_ms > 0 AND p.position_ms * 10 >= p.duration_ms * 9))", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectWatchedDownloadIdsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectWatchedDownloadIds";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectActiveQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectActiveQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectActiveQuery<T> extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectActiveQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerUserId = ownerUserId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(-357969648, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ?\nAND download_status IN (0, 1, 5)  -- PENDING, DOWNLOADING, QUEUED\nORDER BY created_at ASC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectActiveQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectActive";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectCompletedQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectCompletedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectCompletedQuery<T> extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectCompletedQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerUserId = ownerUserId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(-1477316607, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ?\nAND download_status = 3  -- COMPLETED\nORDER BY completed_at DESC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectCompletedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectCompleted";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByIdQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0001\u0010\u00182\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00170\tH\u0016J\n\u0010\u0019\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdQuery<T> extends Query<T> {
        private final String id;
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByIdQuery(DownloadedEpisodeQueries this$0, String id, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.id = id;
            this.ownerUserId = ownerUserId;
        }

        private String getId() {
            return this.id;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(424257628, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE id = ? AND owner_user_id = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(SelectByIdQuery this$0, DownloadedEpisodeQueries this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindString(0, this$0.id);
            $this$executeQuery.bindLong(1, (Long) this$1.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$0.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectById";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByIdInternalQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectByIdInternalQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdInternalQuery<T> extends Query<T> {
        private final String id;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByIdInternalQuery(DownloadedEpisodeQueries this$0, String id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.id = id;
        }

        private String getId() {
            return this.id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.this$0.getDriver().executeQuery(395556665, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE id = ?", mapper, 1, (v1) -> {
                return execute$lambda$0(r5, v1);
            });
        }

        private static final Unit execute$lambda$0(SelectByIdInternalQuery this$0, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindString(0, this$0.id);
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectByIdInternal";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$IsEpisodeDownloadedQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B;\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0001\u0010\u001a2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u00190\nH\u0016J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$IsEpisodeDownloadedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "episodeNumber", "language", "ownerUserId", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;IIIILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getEpisodeNumber", "getLanguage", "getOwnerUserId", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsEpisodeDownloadedQuery<T> extends Query<T> {
        private final int animeId;
        private final int episodeNumber;
        private final int language;
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsEpisodeDownloadedQuery(DownloadedEpisodeQueries this$0, int animeId, int episodeNumber, int language, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.episodeNumber = episodeNumber;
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

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(-1248160310, "SELECT COUNT(*) > 0\nFROM DownloadedEpisodeEntity\nWHERE anime_id = ? AND episode_number = ? AND language = ?\nAND owner_user_id = ?\nAND download_status != 4", mapper, 4, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, IsEpisodeDownloadedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter().encode(Integer.valueOf(this$1.episodeNumber)));
            $this$executeQuery.bindLong(2, (Long) this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter().encode(Integer.valueOf(this$1.language)));
            $this$executeQuery.bindLong(3, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:isEpisodeDownloaded";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectEpisodeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B;\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0001\u0010\u001a2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u00190\nH\u0016J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectEpisodeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "episodeNumber", "language", "ownerUserId", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;IIIILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getEpisodeNumber", "getLanguage", "getOwnerUserId", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectEpisodeQuery<T> extends Query<T> {
        private final int animeId;
        private final int episodeNumber;
        private final int language;
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectEpisodeQuery(DownloadedEpisodeQueries this$0, int animeId, int episodeNumber, int language, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.episodeNumber = episodeNumber;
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

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(1405201713, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE anime_id = ? AND episode_number = ? AND language = ?\nAND owner_user_id = ?\nLIMIT 1", mapper, 4, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectEpisodeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.DownloadedEpisodeEntityAdapter.getEpisode_numberAdapter().encode(Integer.valueOf(this$1.episodeNumber)));
            $this$executeQuery.bindLong(2, (Long) this$0.DownloadedEpisodeEntityAdapter.getLanguageAdapter().encode(Integer.valueOf(this$1.language)));
            $this$executeQuery.bindLong(3, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectEpisode";
        }
    }

    public final Query<DownloadedEpisodeEntity> selectAll(int ownerUserId) {
        C03132 c03132 = C03132.INSTANCE;
        Intrinsics.checkNotNullParameter(c03132, "mapper");
        return new SelectAllQuery(this, ownerUserId, (v2) -> {
            return selectAll$lambda$0(r4, r5, v2);
        });
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$CountValidQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$CountValidQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class CountValidQuery<T> extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountValidQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerUserId = ownerUserId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(1036722587, "SELECT COUNT(*) FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ? AND download_status != 4", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, CountValidQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:countValid";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$TotalDownloadedBytesQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$TotalDownloadedBytesQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class TotalDownloadedBytesQuery<T> extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TotalDownloadedBytesQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerUserId = ownerUserId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(646928782, "SELECT COALESCE(SUM(total_bytes), 0)\nFROM DownloadedEpisodeEntity\nWHERE owner_user_id = ? AND download_status = 3", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, TotalDownloadedBytesQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:totalDownloadedBytes";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectNextPausedQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectNextPausedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectNextPausedQuery<T> extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectNextPausedQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerUserId = ownerUserId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(621677323, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ? AND download_status = 2  -- PAUSED\nORDER BY created_at ASC\nLIMIT 1", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectNextPausedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectNextPaused";
        }
    }

    /* JADX INFO: compiled from: DownloadedEpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectNextQueuedQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries$SelectNextQueuedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "ownerUserId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getOwnerUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectNextQueuedQuery<T> extends Query<T> {
        private final int ownerUserId;
        private /* synthetic */ DownloadedEpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectNextQueuedQuery(DownloadedEpisodeQueries this$0, int ownerUserId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.ownerUserId = ownerUserId;
        }

        private int getOwnerUserId() {
            return this.ownerUserId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"DownloadedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            DownloadedEpisodeQueries downloadedEpisodeQueries = this.this$0;
            return driver.executeQuery(668302160, "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE owner_user_id = ? AND download_status = 5  -- QUEUED\nORDER BY created_at ASC\nLIMIT 1", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(DownloadedEpisodeQueries this$0, SelectNextQueuedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.DownloadedEpisodeEntityAdapter.getOwner_user_idAdapter().encode(Integer.valueOf(this$1.ownerUserId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "DownloadedEpisode.sq:selectNextQueued";
        }
    }

    public final Query<DownloadedEpisodeEntity> selectByAnime(int animeId, int ownerUserId) {
        C03142 c03142 = C03142.INSTANCE;
        Intrinsics.checkNotNullParameter(c03142, "mapper");
        return new SelectByAnimeQuery(this, animeId, ownerUserId, (v2) -> {
            return selectByAnime$lambda$0(r5, r6, v2);
        });
    }

    public final Query<DownloadedEpisodeEntity> selectActive(int ownerUserId) {
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        Intrinsics.checkNotNullParameter(anonymousClass2, "mapper");
        return new SelectActiveQuery(this, ownerUserId, (v2) -> {
            return selectActive$lambda$0(r4, r5, v2);
        });
    }

    private Query<DownloadedEpisodeEntity> selectActiveInternal() {
        C03122 c03122 = C03122.INSTANCE;
        Intrinsics.checkNotNullParameter(c03122, "mapper");
        return QueryKt.Query(2053762029, new String[]{"DownloadedEpisodeEntity"}, getDriver(), "DownloadedEpisode.sq", "selectActiveInternal", "SELECT DownloadedEpisodeEntity.id, DownloadedEpisodeEntity.anime_id, DownloadedEpisodeEntity.anime_name, DownloadedEpisodeEntity.anime_poster, DownloadedEpisodeEntity.episode_number, DownloadedEpisodeEntity.episode_id, DownloadedEpisodeEntity.language, DownloadedEpisodeEntity.server_name, DownloadedEpisodeEntity.player_id, DownloadedEpisodeEntity.download_status, DownloadedEpisodeEntity.download_progress, DownloadedEpisodeEntity.total_bytes, DownloadedEpisodeEntity.downloaded_bytes, DownloadedEpisodeEntity.local_path, DownloadedEpisodeEntity.stream_url, DownloadedEpisodeEntity.created_at, DownloadedEpisodeEntity.completed_at, DownloadedEpisodeEntity.last_error, DownloadedEpisodeEntity.owner_user_id FROM DownloadedEpisodeEntity\nWHERE download_status IN (0, 1, 5)\nORDER BY created_at ASC", (v2) -> {
            return selectActiveInternal$lambda$0(r6, r7, v2);
        });
    }

    public final Query<DownloadedEpisodeEntity> selectCompleted(int ownerUserId) {
        C03172 c03172 = C03172.INSTANCE;
        Intrinsics.checkNotNullParameter(c03172, "mapper");
        return new SelectCompletedQuery(this, ownerUserId, (v2) -> {
            return selectCompleted$lambda$0(r4, r5, v2);
        });
    }

    public final Query<DownloadedEpisodeEntity> selectById(String id, int ownerUserId) {
        Intrinsics.checkNotNullParameter(id, "id");
        C03152 c03152 = C03152.INSTANCE;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(c03152, "mapper");
        return new SelectByIdQuery(this, id, ownerUserId, (v2) -> {
            return selectById$lambda$0(r5, r6, v2);
        });
    }

    public final Query<DownloadedEpisodeEntity> selectByIdInternal(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C03162 c03162 = C03162.INSTANCE;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(c03162, "mapper");
        return new SelectByIdInternalQuery(this, id, (v2) -> {
            return selectByIdInternal$lambda$0(r4, r5, v2);
        });
    }

    public final Query<DownloadedEpisodeEntity> selectEpisode(int animeId, int episodeNumber, int language, int ownerUserId) {
        C03182 c03182 = C03182.INSTANCE;
        Intrinsics.checkNotNullParameter(c03182, "mapper");
        return new SelectEpisodeQuery(this, animeId, episodeNumber, language, ownerUserId, (v2) -> {
            return selectEpisode$lambda$0(r7, r8, v2);
        });
    }

    private Query<DownloadedEpisodeEntity> selectNextPaused(int ownerUserId) {
        C03192 c03192 = C03192.INSTANCE;
        Intrinsics.checkNotNullParameter(c03192, "mapper");
        return new SelectNextPausedQuery(this, ownerUserId, (v2) -> {
            return selectNextPaused$lambda$0(r4, r5, v2);
        });
    }

    public final Query<DownloadedEpisodeEntity> selectNextQueued(int ownerUserId) {
        C03202 c03202 = C03202.INSTANCE;
        Intrinsics.checkNotNullParameter(c03202, "mapper");
        return new SelectNextQueuedQuery(this, ownerUserId, (v2) -> {
            return selectNextQueued$lambda$0(r4, r5, v2);
        });
    }
}
