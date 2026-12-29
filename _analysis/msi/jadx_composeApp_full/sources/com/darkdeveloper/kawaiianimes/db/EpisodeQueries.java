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
import com.darkdeveloper.kawaiianimes.db.episode.GetMaxIdAtUpdatedAt;
import com.darkdeveloper.kawaiianimes.db.episode.GetMaxUpdatedAt;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EpisodeQueries.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\fBCDEFGHIJKLMB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ¬\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ¬\u0001\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\u0015\u001a\u00020\u000fJ¬\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010 \u001a\u00020\u001fJ¤\u0001\u0010!\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000bJ´\u0001\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fJ´\u0001\u0010$\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fJ´\u0001\u0010&\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u008b\u0001\u0010\u0010\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u0002H\f0\u0011J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fJ\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\u0006\u0010(\u001a\u00020\u000fJï\u0001\u0010)\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2Î\u0001\u0010\u0010\u001aÉ\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(,\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H\f0*J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020.0\u000b2\u0006\u0010 \u001a\u00020\u001fJ\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000b2\u0006\u0010\u0015\u001a\u00020\u000fJ\\\u00100\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(3\u0012\u0004\u0012\u0002H\f02J\u001a\u00100\u001a\b\u0012\u0004\u0012\u0002040\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f01J÷\u0001\u00105\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2Î\u0001\u0010\u0010\u001aÉ\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(,\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H\f0*J\u001c\u00105\u001a\b\u0012\u0004\u0012\u0002060\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fJ;\u00107\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(9\u0012\u0004\u0012\u0002H\f08J\f\u00107\u001a\b\u0012\u0004\u0012\u00020:0\u000bJ;\u0010;\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(9\u0012\u0004\u0012\u0002H\f08J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u000bJC\u0010=\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00162#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(9\u0012\u0004\u0012\u0002H\f08J\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u000b2\u0006\u0010\u001a\u001a\u00020\u0016J\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001f0@2\u0006\u0010\u000e\u001a\u00020\u000fJ4\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001f0@2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bO\u0012\b\bP\u0012\u0004\b\u0003\u0010\u0000¨\u0006N"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "PlayerEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;)V", "selectById", "Lapp/cash/sqldelight/Query;", "T", "", "id", "", "mapper", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "number", "anime_id", "", "created_at", "", "ad_rewarded", "updated_at", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity;", "selectByAnimeId", "selectRecent", "value", "", "value_", "selectCalendarLatestEpisodes", "selectByAnimeAndNumber", "animeId", "selectPrevious", "currentNumber", "selectNext", "selectLanguagesForEpisode", "episode_id", "selectRecentWithAnime", "Lkotlin/Function9;", "anime_name", "anime_poster", "anime_banner", "Lcom/darkdeveloper/kawaiianimes/db/SelectRecentWithAnime;", "countByAnime", "countByAnimeIds", "", "Lkotlin/Function2;", "episode_count", "Lcom/darkdeveloper/kawaiianimes/db/CountByAnimeIds;", "selectByAnimeAndNumberWithAnime", "Lcom/darkdeveloper/kawaiianimes/db/SelectByAnimeAndNumberWithAnime;", "getMaxId", "Lkotlin/Function1;", "MAX", "Lcom/darkdeveloper/kawaiianimes/db/GetMaxId;", "getMaxUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/episode/GetMaxUpdatedAt;", "getMaxIdAtUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/episode/GetMaxIdAtUpdatedAt;", "markAdRewarded", "Lapp/cash/sqldelight/db/QueryResult;", "upsert", "SelectByIdQuery", "SelectByAnimeIdQuery", "SelectRecentQuery", "SelectByAnimeAndNumberQuery", "SelectPreviousQuery", "SelectNextQuery", "SelectLanguagesForEpisodeQuery", "SelectRecentWithAnimeQuery", "CountByAnimeQuery", "CountByAnimeIdsQuery", "SelectByAnimeAndNumberWithAnimeQuery", "GetMaxIdAtUpdatedAtQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nEpisodeQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeQueries.kt\ncom/darkdeveloper/kawaiianimes/db/EpisodeQueries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,625:1\n1#2:626\n*E\n"})
public final class EpisodeQueries extends TransacterImpl {
    private final EpisodeEntity.Adapter EpisodeEntityAdapter;
    private final PlayerEntity.Adapter PlayerEntityAdapter;

    @JvmField
    private static int $stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeQueries(SqlDriver driver, EpisodeEntity.Adapter EpisodeEntityAdapter, PlayerEntity.Adapter PlayerEntityAdapter) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(EpisodeEntityAdapter, "EpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter(PlayerEntityAdapter, "PlayerEntityAdapter");
        this.EpisodeEntityAdapter = EpisodeEntityAdapter;
        this.PlayerEntityAdapter = PlayerEntityAdapter;
    }

    private <T> Query<T> selectById(int id, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByIdQuery(this, id, (v2) -> {
            return selectById$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectById$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectById$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectById$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03272 extends FunctionReferenceImpl implements Function6<Integer, Integer, Integer, String, Boolean, String, EpisodeEntity> {
        public static final C03272 INSTANCE = new C03272();

        C03272() {
            super(6, EpisodeEntity.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;)V", 0);
        }

        private static EpisodeEntity invoke(int p0, int p1, int p2, String p3, boolean p4, String p5) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new EpisodeEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            String str = (String) p4;
            boolean zBooleanValue = ((Boolean) p5).booleanValue();
            String str2 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            return new EpisodeEntity(iIntValue, iIntValue2, iIntValue3, str, zBooleanValue, str2);
        }
    }

    private <T> Query<T> selectByAnimeId(int anime_id, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByAnimeIdQuery(this, anime_id, (v2) -> {
            return selectByAnimeId$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectByAnimeId$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectByAnimeId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectByAnimeId$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03262 extends FunctionReferenceImpl implements Function6<Integer, Integer, Integer, String, Boolean, String, EpisodeEntity> {
        public static final C03262 INSTANCE = new C03262();

        C03262() {
            super(6, EpisodeEntity.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;)V", 0);
        }

        private static EpisodeEntity invoke(int p0, int p1, int p2, String p3, boolean p4, String p5) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new EpisodeEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            String str = (String) p4;
            boolean zBooleanValue = ((Boolean) p5).booleanValue();
            String str2 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            return new EpisodeEntity(iIntValue, iIntValue2, iIntValue3, str, zBooleanValue, str2);
        }
    }

    private <T> Query<T> selectRecent(long value, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectRecentQuery(this, value, (v2) -> {
            return selectRecent$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectRecent$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectRecent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectRecent$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03312 extends FunctionReferenceImpl implements Function6<Integer, Integer, Integer, String, Boolean, String, EpisodeEntity> {
        public static final C03312 INSTANCE = new C03312();

        C03312() {
            super(6, EpisodeEntity.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;)V", 0);
        }

        private static EpisodeEntity invoke(int p0, int p1, int p2, String p3, boolean p4, String p5) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new EpisodeEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            String str = (String) p4;
            boolean zBooleanValue = ((Boolean) p5).booleanValue();
            String str2 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            return new EpisodeEntity(iIntValue, iIntValue2, iIntValue3, str, zBooleanValue, str2);
        }
    }

    private <T> Query<T> selectCalendarLatestEpisodes(Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return QueryKt.Query(-1820967026, new String[]{"EpisodeEntity", "AnimeEntity", "PlayerEntity"}, getDriver(), "Episode.sq", "selectCalendarLatestEpisodes", "SELECT e.id, e.number, e.anime_id, e.created_at, e.ad_rewarded, e.updated_at FROM AnimeEntity a\nINNER JOIN EpisodeEntity e ON e.id = (\n    SELECT candidate.id FROM EpisodeEntity candidate\n    WHERE candidate.anime_id = a.id\n      AND EXISTS (SELECT 1 FROM PlayerEntity WHERE episode_id = candidate.id)\n    ORDER BY candidate.number DESC, candidate.id DESC LIMIT 1\n)\nWHERE a.status = 1 AND a.broadcast BETWEEN 1 AND 7", (v2) -> {
            return selectCalendarLatestEpisodes$lambda$0(r6, r7, v2);
        });
    }

    private static final Object selectCalendarLatestEpisodes$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectCalendarLatestEpisodes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectCalendarLatestEpisodes$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03282 extends FunctionReferenceImpl implements Function6<Integer, Integer, Integer, String, Boolean, String, EpisodeEntity> {
        public static final C03282 INSTANCE = new C03282();

        C03282() {
            super(6, EpisodeEntity.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;)V", 0);
        }

        private static EpisodeEntity invoke(int p0, int p1, int p2, String p3, boolean p4, String p5) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new EpisodeEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            String str = (String) p4;
            boolean zBooleanValue = ((Boolean) p5).booleanValue();
            String str2 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            return new EpisodeEntity(iIntValue, iIntValue2, iIntValue3, str, zBooleanValue, str2);
        }
    }

    private <T> Query<T> selectByAnimeAndNumber(int animeId, int number, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByAnimeAndNumberQuery(this, animeId, number, (v2) -> {
            return selectByAnimeAndNumber$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectByAnimeAndNumber$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectByAnimeAndNumber$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectByAnimeAndNumber$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03242 extends FunctionReferenceImpl implements Function6<Integer, Integer, Integer, String, Boolean, String, EpisodeEntity> {
        public static final C03242 INSTANCE = new C03242();

        C03242() {
            super(6, EpisodeEntity.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;)V", 0);
        }

        private static EpisodeEntity invoke(int p0, int p1, int p2, String p3, boolean p4, String p5) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new EpisodeEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            String str = (String) p4;
            boolean zBooleanValue = ((Boolean) p5).booleanValue();
            String str2 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            return new EpisodeEntity(iIntValue, iIntValue2, iIntValue3, str, zBooleanValue, str2);
        }
    }

    private <T> Query<T> selectPrevious(int animeId, int currentNumber, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectPreviousQuery(this, animeId, currentNumber, (v2) -> {
            return selectPrevious$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectPrevious$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectPrevious$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectPrevious$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03302 extends FunctionReferenceImpl implements Function6<Integer, Integer, Integer, String, Boolean, String, EpisodeEntity> {
        public static final C03302 INSTANCE = new C03302();

        C03302() {
            super(6, EpisodeEntity.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;)V", 0);
        }

        private static EpisodeEntity invoke(int p0, int p1, int p2, String p3, boolean p4, String p5) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new EpisodeEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            String str = (String) p4;
            boolean zBooleanValue = ((Boolean) p5).booleanValue();
            String str2 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            return new EpisodeEntity(iIntValue, iIntValue2, iIntValue3, str, zBooleanValue, str2);
        }
    }

    private <T> Query<T> selectNext(int animeId, int currentNumber, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectNextQuery(this, animeId, currentNumber, (v2) -> {
            return selectNext$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectNext$lambda$0(Function6 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectNext$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectNext$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03292 extends FunctionReferenceImpl implements Function6<Integer, Integer, Integer, String, Boolean, String, EpisodeEntity> {
        public static final C03292 INSTANCE = new C03292();

        C03292() {
            super(6, EpisodeEntity.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;)V", 0);
        }

        private static EpisodeEntity invoke(int p0, int p1, int p2, String p3, boolean p4, String p5) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new EpisodeEntity(p0, p1, p2, p3, p4, p5);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            String str = (String) p4;
            boolean zBooleanValue = ((Boolean) p5).booleanValue();
            String str2 = (String) p6;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            return new EpisodeEntity(iIntValue, iIntValue2, iIntValue3, str, zBooleanValue, str2);
        }
    }

    public final Query<String> selectLanguagesForEpisode(int episode_id) {
        return new SelectLanguagesForEpisodeQuery(this, episode_id, EpisodeQueries::selectLanguagesForEpisode$lambda$0);
    }

    private static final String selectLanguagesForEpisode$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        return string;
    }

    private <T> Query<T> selectRecentWithAnime(long value, Function9<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? super String, ? super String, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectRecentWithAnimeQuery(this, value, (v2) -> {
            return selectRecentWithAnime$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectRecentWithAnime$lambda$0(Function9 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(6);
        Intrinsics.checkNotNull(string3);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2, string3, cursor.getString(7), cursor.getString(8));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectRecentWithAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectRecentWithAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03322 extends FunctionReferenceImpl implements Function9<Integer, Integer, Integer, String, Boolean, String, String, String, String, SelectRecentWithAnime> {
        public static final C03322 INSTANCE = new C03322();

        C03322() {
            super(9, SelectRecentWithAnime.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
        }

        private static SelectRecentWithAnime invoke(int p0, int p1, int p2, String p3, boolean p4, String p5, String p6, String p7, String p8) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            Intrinsics.checkNotNullParameter(p6, "p6");
            return new SelectRecentWithAnime(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9) {
            String str = (String) p4;
            String str2 = (String) p6;
            String str3 = (String) p7;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            Intrinsics.checkNotNullParameter(str3, "p6");
            return new SelectRecentWithAnime(((Number) p1).intValue(), ((Number) p2).intValue(), ((Number) p3).intValue(), str, ((Boolean) p5).booleanValue(), str2, str3, (String) p8, (String) p9);
        }
    }

    public final Query<Long> countByAnime(int anime_id) {
        return new CountByAnimeQuery(this, anime_id, EpisodeQueries::countByAnime$lambda$0);
    }

    private static final long countByAnime$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    private <T> Query<T> countByAnimeIds(Collection<Integer> anime_id, Function2<? super Integer, ? super Long, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(anime_id, "anime_id");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new CountByAnimeIdsQuery(this, anime_id, (v2) -> {
            return countByAnimeIds$lambda$0(r4, r5, v2);
        });
    }

    private static final Object countByAnimeIds$lambda$0(Function2 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        return $mapper.invoke(objDecode, l2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$countByAnimeIds$2, reason: invalid class name */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$countByAnimeIds$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Integer, Long, CountByAnimeIds> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(2, CountByAnimeIds.class, "<init>", "<init>(IJ)V", 0);
        }

        private static CountByAnimeIds invoke(int p0, long p1) {
            return new CountByAnimeIds(p0, p1);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return new CountByAnimeIds(((Number) p1).intValue(), ((Number) p2).longValue());
        }
    }

    private <T> Query<T> selectByAnimeAndNumberWithAnime(int animeId, int number, Function9<? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, ? super String, ? super String, ? super String, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectByAnimeAndNumberWithAnimeQuery(this, animeId, number, (v2) -> {
            return selectByAnimeAndNumberWithAnime$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectByAnimeAndNumberWithAnime$lambda$0(Function9 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> idAdapter = this$0.EpisodeEntityAdapter.getIdAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = idAdapter.decode(l);
        ColumnAdapter<Integer, Long> numberAdapter = this$0.EpisodeEntityAdapter.getNumberAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = numberAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.EpisodeEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        String string = cursor.getString(3);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(4);
        Intrinsics.checkNotNull(bool);
        String string2 = cursor.getString(5);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(6);
        Intrinsics.checkNotNull(string3);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, string, bool, string2, string3, cursor.getString(7), cursor.getString(8));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$selectByAnimeAndNumberWithAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$selectByAnimeAndNumberWithAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03252 extends FunctionReferenceImpl implements Function9<Integer, Integer, Integer, String, Boolean, String, String, String, String, SelectByAnimeAndNumberWithAnime> {
        public static final C03252 INSTANCE = new C03252();

        C03252() {
            super(9, SelectByAnimeAndNumberWithAnime.class, "<init>", "<init>(IIILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
        }

        private static SelectByAnimeAndNumberWithAnime invoke(int p0, int p1, int p2, String p3, boolean p4, String p5, String p6, String p7, String p8) {
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p5, "p5");
            Intrinsics.checkNotNullParameter(p6, "p6");
            return new SelectByAnimeAndNumberWithAnime(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9) {
            String str = (String) p4;
            String str2 = (String) p6;
            String str3 = (String) p7;
            Intrinsics.checkNotNullParameter(str, "p3");
            Intrinsics.checkNotNullParameter(str2, "p5");
            Intrinsics.checkNotNullParameter(str3, "p6");
            return new SelectByAnimeAndNumberWithAnime(((Number) p1).intValue(), ((Number) p2).intValue(), ((Number) p3).intValue(), str, ((Boolean) p5).booleanValue(), str2, str3, (String) p8, (String) p9);
        }
    }

    private <T> Query<T> getMaxId(Function1<? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return QueryKt.Query(-1940690306, new String[]{"EpisodeEntity"}, getDriver(), "Episode.sq", "getMaxId", "SELECT MAX(id) FROM EpisodeEntity", (v2) -> {
            return getMaxId$lambda$0(r6, r7, v2);
        });
    }

    private static final Object getMaxId$lambda$0(Function1 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Function1 function1 = $mapper;
        Long l = cursor.getLong(0);
        if (l != null) {
            long it = l.longValue();
            function1 = function1;
            numValueOf = Integer.valueOf(((Number) this$0.EpisodeEntityAdapter.getIdAdapter().decode(Long.valueOf(it))).intValue());
        } else {
            numValueOf = null;
        }
        return function1.invoke(numValueOf);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$getMaxId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$getMaxId$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03212 extends FunctionReferenceImpl implements Function1<Integer, GetMaxId> {
        public static final C03212 INSTANCE = new C03212();

        C03212() {
            super(1, GetMaxId.class, "<init>", "<init>(Ljava/lang/Integer;)V", 0);
        }

        private static GetMaxId invoke(Integer p0) {
            return new GetMaxId(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new GetMaxId((Integer) p1);
        }
    }

    private <T> Query<T> getMaxUpdatedAt(Function1<? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return QueryKt.Query(92275595, new String[]{"EpisodeEntity"}, getDriver(), "Episode.sq", "getMaxUpdatedAt", "SELECT MAX(updated_at) FROM EpisodeEntity", (v1) -> {
            return getMaxUpdatedAt$lambda$0(r6, v1);
        });
    }

    private static final Object getMaxUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return $mapper.invoke(cursor.getString(0));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$getMaxUpdatedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$getMaxUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03232 extends FunctionReferenceImpl implements Function1<String, GetMaxUpdatedAt> {
        public static final C03232 INSTANCE = new C03232();

        C03232() {
            super(1, GetMaxUpdatedAt.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        private static GetMaxUpdatedAt invoke(String p0) {
            return new GetMaxUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new GetMaxUpdatedAt((String) p1);
        }
    }

    private <T> Query<T> getMaxIdAtUpdatedAt(String updated_at, Function1<? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new GetMaxIdAtUpdatedAtQuery(this, updated_at, (v2) -> {
            return getMaxIdAtUpdatedAt$lambda$0(r4, r5, v2);
        });
    }

    private static final Object getMaxIdAtUpdatedAt$lambda$0(Function1 $mapper, EpisodeQueries this$0, SqlCursor cursor) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Function1 function1 = $mapper;
        Long l = cursor.getLong(0);
        if (l != null) {
            long it = l.longValue();
            function1 = function1;
            numValueOf = Integer.valueOf(((Number) this$0.EpisodeEntityAdapter.getIdAdapter().decode(Long.valueOf(it))).intValue());
        } else {
            numValueOf = null;
        }
        return function1.invoke(numValueOf);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.EpisodeQueries$getMaxIdAtUpdatedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$getMaxIdAtUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03222 extends FunctionReferenceImpl implements Function1<Integer, GetMaxIdAtUpdatedAt> {
        public static final C03222 INSTANCE = new C03222();

        C03222() {
            super(1, GetMaxIdAtUpdatedAt.class, "<init>", "<init>(Ljava/lang/Integer;)V", 0);
        }

        private static GetMaxIdAtUpdatedAt invoke(Integer p0) {
            return new GetMaxIdAtUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new GetMaxIdAtUpdatedAt((Integer) p1);
        }
    }

    public final QueryResult<Long> markAdRewarded(int id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-1570485549, "UPDATE EpisodeEntity SET ad_rewarded = 1 WHERE id = ?", 1, (v2) -> {
            return markAdRewarded$lambda$0(r4, r5, v2);
        });
        notifyQueries(-1570485549, EpisodeQueries::markAdRewarded$lambda$1);
        return queryResultExecute;
    }

    private static final Unit markAdRewarded$lambda$0(EpisodeQueries this$0, int $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getIdAdapter().encode(Integer.valueOf($id)));
        return Unit.INSTANCE;
    }

    private static final Unit markAdRewarded$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("EpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> upsert(int number, int anime_id, String created_at, String updated_at, int id) {
        Intrinsics.checkNotNullParameter(created_at, "created_at");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Object objTransactionWithResult$default = Transacter.DefaultImpls.transactionWithResult$default((Transacter) this, false, (v6) -> {
            return upsert$lambda$0(r2, r3, r4, r5, r6, r7, v6);
        }, 1, (Object) null);
        notifyQueries(766482692, EpisodeQueries::upsert$lambda$1$0);
        return (QueryResult) objTransactionWithResult$default;
    }

    private static final QueryResult upsert$lambda$0(EpisodeQueries this$0, int $number, int $anime_id, String $created_at, String $updated_at, int $id, TransactionWithReturn $this$transactionWithResult) {
        Intrinsics.checkNotNullParameter($this$transactionWithResult, "$this$transactionWithResult");
        this$0.getDriver().execute(-2144504907, "UPDATE EpisodeEntity SET\n        number = ?,\n        anime_id = ?,\n        created_at = ?,\n        updated_at = ?\n    WHERE id = ?", 5, (v6) -> {
            return upsert$lambda$0$0(r4, r5, r6, r7, r8, r9, v6);
        });
        return this$0.getDriver().execute(-2144504906, "INSERT OR IGNORE INTO EpisodeEntity(id, number, anime_id, created_at, updated_at)\n    VALUES (?, ?, ?, ?, ?)", 5, (v6) -> {
            return upsert$lambda$0$1(r4, r5, r6, r7, r8, r9, v6);
        });
    }

    private static final Unit upsert$lambda$0$0(EpisodeQueries this$0, int $number, int $anime_id, String $created_at, String $updated_at, int $id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getNumberAdapter().encode(Integer.valueOf($number)));
        $this$execute.bindLong(1, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindString(2, $created_at);
        $this$execute.bindString(3, $updated_at);
        $this$execute.bindLong(4, (Long) this$0.EpisodeEntityAdapter.getIdAdapter().encode(Integer.valueOf($id)));
        return Unit.INSTANCE;
    }

    private static final Unit upsert$lambda$0$1(EpisodeQueries this$0, int $id, int $number, int $anime_id, String $created_at, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getIdAdapter().encode(Integer.valueOf($id)));
        $this$execute.bindLong(1, (Long) this$0.EpisodeEntityAdapter.getNumberAdapter().encode(Integer.valueOf($number)));
        $this$execute.bindLong(2, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindString(3, $created_at);
        $this$execute.bindString(4, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit upsert$lambda$1$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("EpisodeEntity");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByIdQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByIdQuery<T> extends Query<T> {
        private final int id;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByIdQuery(EpisodeQueries this$0, int id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.id = id;
        }

        private int getId() {
            return this.id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery(-229723069, "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity WHERE id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectByIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getIdAdapter().encode(Integer.valueOf(this$1.id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectById";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeIdQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeIdQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByAnimeIdQuery<T> extends Query<T> {
        private final int anime_id;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByAnimeIdQuery(EpisodeQueries this$0, int anime_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = anime_id;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery(1492110983, "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity WHERE anime_id = ? ORDER BY number DESC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectByAnimeIdQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.anime_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectByAnimeId";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectRecentQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectRecentQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "value", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;JLkotlin/jvm/functions/Function1;)V", "getValue", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectRecentQuery<T> extends Query<T> {
        private final long value;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectRecentQuery(EpisodeQueries this$0, long value, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.value = value;
        }

        private long getValue() {
            return this.value;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity", "PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity", "PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.this$0.getDriver().executeQuery(-1280162164, "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity\nWHERE EXISTS (SELECT 1 FROM PlayerEntity WHERE episode_id = EpisodeEntity.id)\nORDER BY created_at DESC LIMIT ?", mapper, 1, (v1) -> {
                return execute$lambda$0(r5, v1);
            });
        }

        private static final Unit execute$lambda$0(SelectRecentQuery this$0, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, Long.valueOf(this$0.value));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectRecent";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeAndNumberQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeAndNumberQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "number", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByAnimeAndNumberQuery<T> extends Query<T> {
        private final int animeId;
        private final int number;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByAnimeAndNumberQuery(EpisodeQueries this$0, int animeId, int number, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.number = number;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getNumber() {
            return this.number;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery(677400852, "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity WHERE anime_id = ? AND number = ? LIMIT 1", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectByAnimeAndNumberQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.EpisodeEntityAdapter.getNumberAdapter().encode(Integer.valueOf(this$1.number)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectByAnimeAndNumber";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectPreviousQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectPreviousQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "currentNumber", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getCurrentNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectPreviousQuery<T> extends Query<T> {
        private final int animeId;
        private final int currentNumber;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectPreviousQuery(EpisodeQueries this$0, int animeId, int currentNumber, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.currentNumber = currentNumber;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getCurrentNumber() {
            return this.currentNumber;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery(1954575080, "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity\nWHERE anime_id = ? AND number < ?\nORDER BY number DESC LIMIT 1", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectPreviousQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.EpisodeEntityAdapter.getNumberAdapter().encode(Integer.valueOf(this$1.currentNumber)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectPrevious";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectNextQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectNextQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "currentNumber", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getCurrentNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectNextQuery<T> extends Query<T> {
        private final int animeId;
        private final int currentNumber;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectNextQuery(EpisodeQueries this$0, int animeId, int currentNumber, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.currentNumber = currentNumber;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getCurrentNumber() {
            return this.currentNumber;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery(-229383324, "SELECT EpisodeEntity.id, EpisodeEntity.number, EpisodeEntity.anime_id, EpisodeEntity.created_at, EpisodeEntity.ad_rewarded, EpisodeEntity.updated_at FROM EpisodeEntity\nWHERE anime_id = ? AND number > ?\nORDER BY number ASC LIMIT 1", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectNextQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.EpisodeEntityAdapter.getNumberAdapter().encode(Integer.valueOf(this$1.currentNumber)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectNext";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectLanguagesForEpisodeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectLanguagesForEpisodeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectLanguagesForEpisodeQuery<T> extends Query<T> {
        private final int episode_id;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectLanguagesForEpisodeQuery(EpisodeQueries this$0, int episode_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.episode_id = episode_id;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery(-781604132, "SELECT DISTINCT p.language FROM PlayerEntity p\nWHERE p.episode_id = ? ORDER BY p.language ASC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectLanguagesForEpisodeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.PlayerEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf(this$1.episode_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectLanguagesForEpisode";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectRecentWithAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectRecentWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "value", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;JLkotlin/jvm/functions/Function1;)V", "getValue", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectRecentWithAnimeQuery<T> extends Query<T> {
        private final long value;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectRecentWithAnimeQuery(EpisodeQueries this$0, long value, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.value = value;
        }

        private long getValue() {
            return this.value;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity", "AnimeEntity", "PlayerEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity", "AnimeEntity", "PlayerEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.this$0.getDriver().executeQuery(-1378491870, "SELECT e.id, e.number, e.anime_id, e.created_at, e.ad_rewarded, e.updated_at, a.name AS anime_name, a.poster AS anime_poster, a.banner AS anime_banner\nFROM EpisodeEntity e\nINNER JOIN AnimeEntity a ON a.id = e.anime_id\nWHERE EXISTS (SELECT 1 FROM PlayerEntity WHERE episode_id = e.id)\n  AND (a.status = 1 OR e.id = (SELECT MAX(id) FROM EpisodeEntity WHERE anime_id = e.anime_id))\nORDER BY e.created_at DESC\nLIMIT ?", mapper, 1, (v1) -> {
                return execute$lambda$0(r5, v1);
            });
        }

        private static final Unit execute$lambda$0(SelectRecentWithAnimeQuery this$0, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, Long.valueOf(this$0.value));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectRecentWithAnime";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;ILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class CountByAnimeQuery<T> extends Query<T> {
        private final int anime_id;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountByAnimeQuery(EpisodeQueries this$0, int anime_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = anime_id;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery(-1474890141, "SELECT COUNT(*) FROM EpisodeEntity WHERE anime_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(EpisodeQueries this$0, CountByAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.anime_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:countByAnime";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeIdsQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J.\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\u0004\b\u0001\u0010\u00152\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00150\u00140\bH\u0016J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeIdsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V", "getAnime_id", "()Ljava/util/Collection;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nEpisodeQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeQueries.kt\ncom/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeIdsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,625:1\n2199#2,2:626\n*S KotlinDebug\n*F\n+ 1 EpisodeQueries.kt\ncom/darkdeveloper/kawaiianimes/db/EpisodeQueries$CountByAnimeIdsQuery\n*L\n568#1:626,2\n*E\n"})
    private final class CountByAnimeIdsQuery<T> extends Query<T> {
        private final Collection<Integer> anime_id;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountByAnimeIdsQuery(EpisodeQueries this$0, Collection<Integer> collection, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(collection, "anime_id");
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = collection;
        }

        private Collection<Integer> getAnime_id() {
            return this.anime_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            String anime_idIndexes = this.this$0.createArguments(this.anime_id.size());
            SqlDriver driver = this.this$0.getDriver();
            String strTrimMargin$default = StringsKt.trimMargin$default("\n          |SELECT anime_id, COUNT(*) AS episode_count\n          |FROM EpisodeEntity\n          |WHERE anime_id IN " + anime_idIndexes + "\n          |GROUP BY anime_id\n          ", (String) null, 1, (Object) null);
            int size = this.anime_id.size();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery((Integer) null, strTrimMargin$default, mapper, size, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(CountByAnimeIdsQuery countByAnimeIdsQuery, EpisodeQueries episodeQueries, SqlPreparedStatement sqlPreparedStatement) {
            Intrinsics.checkNotNullParameter(sqlPreparedStatement, "$this$executeQuery");
            int i = 0;
            Iterator<T> it = countByAnimeIdsQuery.anime_id.iterator();
            while (it.hasNext()) {
                int i2 = i;
                i = i2 + 1;
                sqlPreparedStatement.bindLong(i2, (Long) episodeQueries.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(((Number) it.next()).intValue())));
            }
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:countByAnimeIds";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeAndNumberWithAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$SelectByAnimeAndNumberWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "animeId", "", "number", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;IILkotlin/jvm/functions/Function1;)V", "getAnimeId", "()I", "getNumber", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectByAnimeAndNumberWithAnimeQuery<T> extends Query<T> {
        private final int animeId;
        private final int number;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectByAnimeAndNumberWithAnimeQuery(EpisodeQueries this$0, int animeId, int number, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.animeId = animeId;
            this.number = number;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getNumber() {
            return this.number;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity", "AnimeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity", "AnimeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            EpisodeQueries episodeQueries = this.this$0;
            return driver.executeQuery(1113010330, "SELECT e.id, e.number, e.anime_id, e.created_at, e.ad_rewarded, e.updated_at, a.name AS anime_name, a.poster AS anime_poster, a.banner AS anime_banner\nFROM EpisodeEntity e\nINNER JOIN AnimeEntity a ON a.id = e.anime_id\nWHERE e.anime_id = ? AND e.number = ?\nLIMIT 1", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(EpisodeQueries this$0, SelectByAnimeAndNumberWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.EpisodeEntityAdapter.getNumberAdapter().encode(Integer.valueOf(this$1.number)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:selectByAnimeAndNumberWithAnime";
        }
    }

    /* JADX INFO: compiled from: EpisodeQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeQueries$GetMaxIdAtUpdatedAtQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries$GetMaxIdAtUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "updated_at", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/EpisodeQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getUpdated_at", "()Ljava/lang/String;", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "KawaiiAnimesKMP:composeApp"})
    private final class GetMaxIdAtUpdatedAtQuery<T> extends Query<T> {
        private final String updated_at;
        private /* synthetic */ EpisodeQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetMaxIdAtUpdatedAtQuery(EpisodeQueries this$0, String updated_at, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(updated_at, "updated_at");
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.updated_at = updated_at;
        }

        private String getUpdated_at() {
            return this.updated_at;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.this$0.getDriver().executeQuery(1817323005, "SELECT MAX(id) FROM EpisodeEntity WHERE updated_at = ?", mapper, 1, (v1) -> {
                return execute$lambda$0(r5, v1);
            });
        }

        private static final Unit execute$lambda$0(GetMaxIdAtUpdatedAtQuery this$0, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindString(0, this$0.updated_at);
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "Episode.sq:getMaxIdAtUpdatedAt";
        }
    }

    public final Query<EpisodeEntity> selectById(int id) {
        C03272 c03272 = C03272.INSTANCE;
        Intrinsics.checkNotNullParameter(c03272, "mapper");
        return new SelectByIdQuery(this, id, (v2) -> {
            return selectById$lambda$0(r4, r5, v2);
        });
    }

    public final Query<EpisodeEntity> selectByAnimeId(int anime_id) {
        C03262 c03262 = C03262.INSTANCE;
        Intrinsics.checkNotNullParameter(c03262, "mapper");
        return new SelectByAnimeIdQuery(this, anime_id, (v2) -> {
            return selectByAnimeId$lambda$0(r4, r5, v2);
        });
    }

    private Query<EpisodeEntity> selectRecent(long value_) {
        C03312 c03312 = C03312.INSTANCE;
        Intrinsics.checkNotNullParameter(c03312, "mapper");
        return new SelectRecentQuery(this, value_, (v2) -> {
            return selectRecent$lambda$0(r4, r5, v2);
        });
    }

    public final Query<EpisodeEntity> selectCalendarLatestEpisodes() {
        C03282 c03282 = C03282.INSTANCE;
        Intrinsics.checkNotNullParameter(c03282, "mapper");
        return QueryKt.Query(-1820967026, new String[]{"EpisodeEntity", "AnimeEntity", "PlayerEntity"}, getDriver(), "Episode.sq", "selectCalendarLatestEpisodes", "SELECT e.id, e.number, e.anime_id, e.created_at, e.ad_rewarded, e.updated_at FROM AnimeEntity a\nINNER JOIN EpisodeEntity e ON e.id = (\n    SELECT candidate.id FROM EpisodeEntity candidate\n    WHERE candidate.anime_id = a.id\n      AND EXISTS (SELECT 1 FROM PlayerEntity WHERE episode_id = candidate.id)\n    ORDER BY candidate.number DESC, candidate.id DESC LIMIT 1\n)\nWHERE a.status = 1 AND a.broadcast BETWEEN 1 AND 7", (v2) -> {
            return selectCalendarLatestEpisodes$lambda$0(r6, r7, v2);
        });
    }

    public final Query<EpisodeEntity> selectByAnimeAndNumber(int animeId, int number) {
        C03242 c03242 = C03242.INSTANCE;
        Intrinsics.checkNotNullParameter(c03242, "mapper");
        return new SelectByAnimeAndNumberQuery(this, animeId, number, (v2) -> {
            return selectByAnimeAndNumber$lambda$0(r5, r6, v2);
        });
    }

    public final Query<EpisodeEntity> selectPrevious(int animeId, int currentNumber) {
        C03302 c03302 = C03302.INSTANCE;
        Intrinsics.checkNotNullParameter(c03302, "mapper");
        return new SelectPreviousQuery(this, animeId, currentNumber, (v2) -> {
            return selectPrevious$lambda$0(r5, r6, v2);
        });
    }

    public final Query<EpisodeEntity> selectNext(int animeId, int currentNumber) {
        C03292 c03292 = C03292.INSTANCE;
        Intrinsics.checkNotNullParameter(c03292, "mapper");
        return new SelectNextQuery(this, animeId, currentNumber, (v2) -> {
            return selectNext$lambda$0(r5, r6, v2);
        });
    }

    public final Query<SelectRecentWithAnime> selectRecentWithAnime(long value_) {
        C03322 c03322 = C03322.INSTANCE;
        Intrinsics.checkNotNullParameter(c03322, "mapper");
        return new SelectRecentWithAnimeQuery(this, value_, (v2) -> {
            return selectRecentWithAnime$lambda$0(r4, r5, v2);
        });
    }

    public final Query<CountByAnimeIds> countByAnimeIds(Collection<Integer> anime_id) {
        Intrinsics.checkNotNullParameter(anime_id, "anime_id");
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        Intrinsics.checkNotNullParameter(anime_id, "anime_id");
        Intrinsics.checkNotNullParameter(anonymousClass2, "mapper");
        return new CountByAnimeIdsQuery(this, anime_id, (v2) -> {
            return countByAnimeIds$lambda$0(r4, r5, v2);
        });
    }

    public final Query<SelectByAnimeAndNumberWithAnime> selectByAnimeAndNumberWithAnime(int animeId, int number) {
        C03252 c03252 = C03252.INSTANCE;
        Intrinsics.checkNotNullParameter(c03252, "mapper");
        return new SelectByAnimeAndNumberWithAnimeQuery(this, animeId, number, (v2) -> {
            return selectByAnimeAndNumberWithAnime$lambda$0(r5, r6, v2);
        });
    }

    private Query<GetMaxId> getMaxId() {
        C03212 c03212 = C03212.INSTANCE;
        Intrinsics.checkNotNullParameter(c03212, "mapper");
        return QueryKt.Query(-1940690306, new String[]{"EpisodeEntity"}, getDriver(), "Episode.sq", "getMaxId", "SELECT MAX(id) FROM EpisodeEntity", (v2) -> {
            return getMaxId$lambda$0(r6, r7, v2);
        });
    }

    public final Query<GetMaxUpdatedAt> getMaxUpdatedAt() {
        C03232 c03232 = C03232.INSTANCE;
        Intrinsics.checkNotNullParameter(c03232, "mapper");
        return QueryKt.Query(92275595, new String[]{"EpisodeEntity"}, getDriver(), "Episode.sq", "getMaxUpdatedAt", "SELECT MAX(updated_at) FROM EpisodeEntity", (v1) -> {
            return getMaxUpdatedAt$lambda$0(r6, v1);
        });
    }

    public final Query<GetMaxIdAtUpdatedAt> getMaxIdAtUpdatedAt(String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        C03222 c03222 = C03222.INSTANCE;
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(c03222, "mapper");
        return new GetMaxIdAtUpdatedAtQuery(this, updated_at, (v2) -> {
            return getMaxIdAtUpdatedAt$lambda$0(r4, r5, v2);
        });
    }
}
