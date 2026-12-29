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
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UserDataQueries.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:@\u009e\u0001\u009f\u0001 \u0001¡\u0001¢\u0001£\u0001¤\u0001¥\u0001¦\u0001§\u0001¨\u0001©\u0001ª\u0001«\u0001¬\u0001\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001²\u0001³\u0001´\u0001µ\u0001¶\u0001·\u0001¸\u0001¹\u0001º\u0001»\u0001¼\u0001½\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J,\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001aJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJV\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H 0#J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020)0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJC\u0010+\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020.0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u00101\u001a\u00020\u001aJV\u00102\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H 0#J\u0014\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJC\u00105\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u00105\u001a\b\u0012\u0004\u0012\u0002060\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJV\u00108\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H 0#J\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002090\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJC\u0010;\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJV\u0010>\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0004\u0012\u0002H 0#J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJC\u0010A\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJÅ\u0001\u0010C\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2¤\u0001\u0010\"\u001a\u009f\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002H 0DJ\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020J0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJÅ\u0001\u0010K\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2¤\u0001\u0010\"\u001a\u009f\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002H 0DJ\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJÅ\u0001\u0010M\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2¤\u0001\u0010\"\u001a\u009f\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002H 0DJ\u0014\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJÅ\u0001\u0010O\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2¤\u0001\u0010\"\u001a\u009f\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(F\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(I\u0012\u0004\u0012\u0002H 0DJ\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u009b\u0002\u0010Q\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u00101\u001a\u00020\u001a2ú\u0001\u0010\"\u001aõ\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110W¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(E\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(G\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(Y\u0012\u0015\u0012\u0013\u0018\u00010\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(Z\u0012\u0004\u0012\u0002H 0RJ\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020[0\u00172\u0006\u00101\u001a\u00020\u001aJÞ\u0001\u0010\\\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2µ\u0001\u0010\"\u001a°\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110W¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0004\u0012\u0002H 0]J\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020^0\u00172\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJÞ\u0001\u0010_\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2µ\u0001\u0010\"\u001a°\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110W¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0004\u0012\u0002H 0]J\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJÖ\u0001\u0010`\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u00101\u001a\u00020\u001a2µ\u0001\u0010\"\u001a°\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110W¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0004\u0012\u0002H 0]J\u0014\u0010`\u001a\b\u0012\u0004\u0012\u00020^0\u00172\u0006\u00101\u001a\u00020\u001aJ$\u0010a\u001a\b\u0012\u0004\u0012\u00020W0\u00172\u0006\u0010b\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001a2\u0006\u0010c\u001a\u00020\u001aJC\u0010d\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(-\u0012\u0004\u0012\u0002H 0,J\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010f\u001a\b\u0012\u0004\u0012\u00020W0\u00172\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0082\u0001\u0010h\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010i\u001a\u00020\u00182b\u0010\"\u001a^\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(k\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(l\u0012\u0004\u0012\u0002H 0jJ\u0014\u0010h\u001a\b\u0012\u0004\u0012\u00020m0\u00172\u0006\u0010n\u001a\u00020\u0018J\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017JÖ\u0001\u0010u\u001a\b\u0012\u0004\u0012\u0002H 0\u0017\"\b\b\u0000\u0010 *\u00020!2\u0006\u0010\u0019\u001a\u00020\u001a2µ\u0001\u0010\"\u001a°\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(S\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(T\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110'¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110W¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(X\u0012\u0004\u0012\u0002H 0]J\u0014\u0010u\u001a\b\u0012\u0004\u0012\u00020^0\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ$\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001c\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ$\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001c\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ$\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001c\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ%\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0015\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ&\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010c\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001a2\u0007\u0010\u0084\u0001\u001a\u00020'JM\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020\u00182\u0006\u0010V\u001a\u00020\u00182\u0006\u0010X\u001a\u00020W2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u001d\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0015\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ.\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0007\u0010\u008a\u0001\u001a\u00020'J\u001d\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ%\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\u0006\u0010k\u001a\u00020'¢\u0006\u0003\u0010\u008d\u0001J\u0015\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010&\u001a\u00020\u001aJ\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\u0015\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ\u001d\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u001d\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'J\u0015\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001aJ\u001e\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w2\u0006\u0010\u0019\u001a\u00020\u001a2\u0007\u0010\u008a\u0001\u001a\u00020'J\r\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wJ\r\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180wR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u000e\b¿\u0001\u0012\t\bÀ\u0001\u0012\u0004\b\u0003\u0010\u0000¨\u0006¾\u0001"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;", "Lapp/cash/sqldelight/TransacterImpl;", "driver", "Lapp/cash/sqldelight/db/SqlDriver;", "UserFavoriteAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserFavorite$Adapter;", "UserWatchingAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatching$Adapter;", "UserViewAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserView$Adapter;", "UserWatchLaterAdapter", "Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;", "WatchProgressEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;", "EpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "ViewedEpisodeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;", "SearchedAnimeEntityAdapter", "Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;Lcom/darkdeveloper/kawaiianimes/db/UserFavorite$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserWatching$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserView$Adapter;Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;)V", "hasAnyLocalLists", "Lapp/cash/sqldelight/Query;", "", "user_id", "", "user_id_", "user_id__", "user_id___", "selectFavorites", "selectFavoritesForSync", "T", "", "mapper", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "anime_id", "", "updated_at", "Lcom/darkdeveloper/kawaiianimes/db/SelectFavoritesForSync;", "isFavorite", "maxFavoriteUpdatedAt", "Lkotlin/Function1;", "MAX", "Lcom/darkdeveloper/kawaiianimes/db/MaxFavoriteUpdatedAt;", "selectWatching", "selectFollowedAnimeIds", "userId", "selectWatchingForSync", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchingForSync;", "isWatching", "maxWatchingUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/MaxWatchingUpdatedAt;", "selectViews", "selectViewsForSync", "Lcom/darkdeveloper/kawaiianimes/db/SelectViewsForSync;", "isView", "maxViewUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/MaxViewUpdatedAt;", "selectWatchLater", "selectWatchLaterForSync", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchLaterForSync;", "isWatchLater", "maxWatchLaterUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/MaxWatchLaterUpdatedAt;", "selectFavoritesWithAnime", "Lkotlin/Function7;", "anime_name", "anime_name_alternative", "anime_poster", "anime_type", "episode_count", "Lcom/darkdeveloper/kawaiianimes/db/SelectFavoritesWithAnime;", "selectWatchingWithAnime", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchingWithAnime;", "selectViewsWithAnime", "Lcom/darkdeveloper/kawaiianimes/db/SelectViewsWithAnime;", "selectWatchLaterWithAnime", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchLaterWithAnime;", "selectKeepWatchingWithAnime", "Lkotlin/Function11;", "episode_id", "episode_number", "position_ms", "duration_ms", "", "completed", "anime_banner", "next_episode_number", "Lcom/darkdeveloper/kawaiianimes/db/SelectKeepWatchingWithAnime;", "selectProgressByEpisode", "Lkotlin/Function8;", "Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity;", "selectProgressByAnime", "getLatestProgressForSync", "shouldAutoCompleteAnime", "episodeId", "animeId", "maxProgressUpdatedAt", "Lcom/darkdeveloper/kawaiianimes/db/MaxProgressUpdatedAt;", "isEpisodeViewed", "selectViewedEpisodeIds", "selectSearchedAnimes", "value", "Lkotlin/Function4;", "visited_at", "poster", "Lcom/darkdeveloper/kawaiianimes/db/SelectSearchedAnimes;", "value_", "countGuestData", "countGuestFavorites", "countGuestWatching", "countGuestViews", "countGuestWatchLater", "countGuestProgress", "getAllProgress", "insertFavorite", "Lapp/cash/sqldelight/db/QueryResult;", "deleteFavorite", "deleteAllFavoritesForUser", "insertWatching", "deleteWatching", "deleteAllWatchingForUser", "insertView", "deleteView", "deleteAllViewsForUser", "insertWatchLater", "deleteWatchLater", "deleteAllWatchLaterForUser", "deleteAnimeProgressBefore", "deletedAt", "upsertProgress", "deleteProgressByEpisode", "deleteProgressByAnime", "deleteAllProgressForUser", "markEpisodeViewed", "viewed_at", "unmarkEpisodeViewed", "insertSearchedAnime", "(Ljava/lang/Integer;Ljava/lang/String;)Lapp/cash/sqldelight/db/QueryResult;", "deleteSearchedAnime", "clearSearchedAnimes", "trimSearchedAnimes", "deleteGuestConflictsProgress", "migrateFavorites", "migrateWatching", "migrateViews", "migrateWatchLater", "migrateProgress", "migrateViewedEpisodes", "deleteGuestFavorite", "deleteGuestWatching", "deleteGuestView", "deleteGuestWatchLater", "deleteGuestProgress", "deleteGuestViewed", "HasAnyLocalListsQuery", "SelectFavoritesQuery", "SelectFavoritesForSyncQuery", "IsFavoriteQuery", "MaxFavoriteUpdatedAtQuery", "SelectWatchingQuery", "SelectFollowedAnimeIdsQuery", "SelectWatchingForSyncQuery", "IsWatchingQuery", "MaxWatchingUpdatedAtQuery", "SelectViewsQuery", "SelectViewsForSyncQuery", "IsViewQuery", "MaxViewUpdatedAtQuery", "SelectWatchLaterQuery", "SelectWatchLaterForSyncQuery", "IsWatchLaterQuery", "MaxWatchLaterUpdatedAtQuery", "SelectFavoritesWithAnimeQuery", "SelectWatchingWithAnimeQuery", "SelectViewsWithAnimeQuery", "SelectWatchLaterWithAnimeQuery", "SelectKeepWatchingWithAnimeQuery", "SelectProgressByEpisodeQuery", "SelectProgressByAnimeQuery", "GetLatestProgressForSyncQuery", "ShouldAutoCompleteAnimeQuery", "MaxProgressUpdatedAtQuery", "IsEpisodeViewedQuery", "SelectViewedEpisodeIdsQuery", "SelectSearchedAnimesQuery", "GetAllProgressQuery", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nUserDataQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserDataQueries.kt\ncom/darkdeveloper/kawaiianimes/db/UserDataQueries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1818:1\n1#2:1819\n*E\n"})
public final class UserDataQueries extends TransacterImpl {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataQueries(SqlDriver driver, UserFavorite.Adapter UserFavoriteAdapter, UserWatching.Adapter UserWatchingAdapter, UserView.Adapter UserViewAdapter, UserWatchLater.Adapter UserWatchLaterAdapter, WatchProgressEntity.Adapter WatchProgressEntityAdapter, EpisodeEntity.Adapter EpisodeEntityAdapter, ViewedEpisodeEntity.Adapter ViewedEpisodeEntityAdapter, SearchedAnimeEntity.Adapter SearchedAnimeEntityAdapter) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(UserFavoriteAdapter, "UserFavoriteAdapter");
        Intrinsics.checkNotNullParameter(UserWatchingAdapter, "UserWatchingAdapter");
        Intrinsics.checkNotNullParameter(UserViewAdapter, "UserViewAdapter");
        Intrinsics.checkNotNullParameter(UserWatchLaterAdapter, "UserWatchLaterAdapter");
        Intrinsics.checkNotNullParameter(WatchProgressEntityAdapter, "WatchProgressEntityAdapter");
        Intrinsics.checkNotNullParameter(EpisodeEntityAdapter, "EpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter(ViewedEpisodeEntityAdapter, "ViewedEpisodeEntityAdapter");
        Intrinsics.checkNotNullParameter(SearchedAnimeEntityAdapter, "SearchedAnimeEntityAdapter");
        this.UserFavoriteAdapter = UserFavoriteAdapter;
        this.UserWatchingAdapter = UserWatchingAdapter;
        this.UserViewAdapter = UserViewAdapter;
        this.UserWatchLaterAdapter = UserWatchLaterAdapter;
        this.WatchProgressEntityAdapter = WatchProgressEntityAdapter;
        this.EpisodeEntityAdapter = EpisodeEntityAdapter;
        this.ViewedEpisodeEntityAdapter = ViewedEpisodeEntityAdapter;
        this.SearchedAnimeEntityAdapter = SearchedAnimeEntityAdapter;
    }

    public final Query<Long> hasAnyLocalLists(int user_id, int user_id_, int user_id__, int user_id___) {
        return new HasAnyLocalListsQuery(this, user_id, user_id_, user_id__, user_id___, UserDataQueries::hasAnyLocalLists$lambda$0);
    }

    private static final long hasAnyLocalLists$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final Query<Integer> selectFavorites(int user_id) {
        return new SelectFavoritesQuery(this, user_id, (v1) -> {
            return selectFavorites$lambda$0(r4, v1);
        });
    }

    private static final int selectFavorites$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserFavoriteAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return ((Number) anime_idAdapter.decode(l)).intValue();
    }

    private <T> Query<T> selectFavoritesForSync(int user_id, Function2<? super Integer, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectFavoritesForSyncQuery(this, user_id, (v2) -> {
            return selectFavoritesForSync$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectFavoritesForSync$lambda$0(Function2 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserFavoriteAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        return $mapper.invoke(objDecode, string);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectFavoritesForSync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectFavoritesForSync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03472 extends FunctionReferenceImpl implements Function2<Integer, String, SelectFavoritesForSync> {
        public static final C03472 INSTANCE = new C03472();

        C03472() {
            super(2, SelectFavoritesForSync.class, "<init>", "<init>(ILjava/lang/String;)V", 0);
        }

        private static SelectFavoritesForSync invoke(int p0, String p1) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            return new SelectFavoritesForSync(p0, p1);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            Intrinsics.checkNotNullParameter(str, "p1");
            return new SelectFavoritesForSync(iIntValue, str);
        }
    }

    public final Query<Long> isFavorite(int anime_id, int user_id) {
        return new IsFavoriteQuery(this, anime_id, user_id, UserDataQueries::isFavorite$lambda$0);
    }

    private static final long isFavorite$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    private <T> Query<T> maxFavoriteUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new MaxFavoriteUpdatedAtQuery(this, user_id, (v1) -> {
            return maxFavoriteUpdatedAt$lambda$0(r4, v1);
        });
    }

    private static final Object maxFavoriteUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return $mapper.invoke(cursor.getString(0));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$maxFavoriteUpdatedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$maxFavoriteUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03422 extends FunctionReferenceImpl implements Function1<String, MaxFavoriteUpdatedAt> {
        public static final C03422 INSTANCE = new C03422();

        C03422() {
            super(1, MaxFavoriteUpdatedAt.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        private static MaxFavoriteUpdatedAt invoke(String p0) {
            return new MaxFavoriteUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new MaxFavoriteUpdatedAt((String) p1);
        }
    }

    public final Query<Integer> selectWatching(int user_id) {
        return new SelectWatchingQuery(this, user_id, (v1) -> {
            return selectWatching$lambda$0(r4, v1);
        });
    }

    private static final int selectWatching$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserWatchingAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return ((Number) anime_idAdapter.decode(l)).intValue();
    }

    public final Query<Integer> selectFollowedAnimeIds(int userId) {
        if (!(SetsKt.setOf(new ColumnAdapter[]{this.UserWatchingAdapter.getAnime_idAdapter(), this.UserWatchLaterAdapter.getAnime_idAdapter()}).size() == 1)) {
            throw new IllegalStateException("Adapter types are expected to be identical.".toString());
        }
        return new SelectFollowedAnimeIdsQuery(this, userId, (v1) -> {
            return selectFollowedAnimeIds$lambda$1(r4, v1);
        });
    }

    private static final int selectFollowedAnimeIds$lambda$1(UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserWatchingAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return ((Number) anime_idAdapter.decode(l)).intValue();
    }

    private <T> Query<T> selectWatchingForSync(int user_id, Function2<? super Integer, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectWatchingForSyncQuery(this, user_id, (v2) -> {
            return selectWatchingForSync$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectWatchingForSync$lambda$0(Function2 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserWatchingAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        return $mapper.invoke(objDecode, string);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectWatchingForSync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectWatchingForSync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03572 extends FunctionReferenceImpl implements Function2<Integer, String, SelectWatchingForSync> {
        public static final C03572 INSTANCE = new C03572();

        C03572() {
            super(2, SelectWatchingForSync.class, "<init>", "<init>(ILjava/lang/String;)V", 0);
        }

        private static SelectWatchingForSync invoke(int p0, String p1) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            return new SelectWatchingForSync(p0, p1);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            Intrinsics.checkNotNullParameter(str, "p1");
            return new SelectWatchingForSync(iIntValue, str);
        }
    }

    public final Query<Long> isWatching(int anime_id, int user_id) {
        return new IsWatchingQuery(this, anime_id, user_id, UserDataQueries::isWatching$lambda$0);
    }

    private static final long isWatching$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    private <T> Query<T> maxWatchingUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new MaxWatchingUpdatedAtQuery(this, user_id, (v1) -> {
            return maxWatchingUpdatedAt$lambda$0(r4, v1);
        });
    }

    private static final Object maxWatchingUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return $mapper.invoke(cursor.getString(0));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$maxWatchingUpdatedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$maxWatchingUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03462 extends FunctionReferenceImpl implements Function1<String, MaxWatchingUpdatedAt> {
        public static final C03462 INSTANCE = new C03462();

        C03462() {
            super(1, MaxWatchingUpdatedAt.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        private static MaxWatchingUpdatedAt invoke(String p0) {
            return new MaxWatchingUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new MaxWatchingUpdatedAt((String) p1);
        }
    }

    public final Query<Integer> selectViews(int user_id) {
        return new SelectViewsQuery(this, user_id, (v1) -> {
            return selectViews$lambda$0(r4, v1);
        });
    }

    private static final int selectViews$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserViewAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return ((Number) anime_idAdapter.decode(l)).intValue();
    }

    private <T> Query<T> selectViewsForSync(int user_id, Function2<? super Integer, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectViewsForSyncQuery(this, user_id, (v2) -> {
            return selectViewsForSync$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectViewsForSync$lambda$0(Function2 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserViewAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        return $mapper.invoke(objDecode, string);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectViewsForSync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectViewsForSync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03532 extends FunctionReferenceImpl implements Function2<Integer, String, SelectViewsForSync> {
        public static final C03532 INSTANCE = new C03532();

        C03532() {
            super(2, SelectViewsForSync.class, "<init>", "<init>(ILjava/lang/String;)V", 0);
        }

        private static SelectViewsForSync invoke(int p0, String p1) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            return new SelectViewsForSync(p0, p1);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            Intrinsics.checkNotNullParameter(str, "p1");
            return new SelectViewsForSync(iIntValue, str);
        }
    }

    public final Query<Long> isView(int anime_id, int user_id) {
        return new IsViewQuery(this, anime_id, user_id, UserDataQueries::isView$lambda$0);
    }

    private static final long isView$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    private <T> Query<T> maxViewUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new MaxViewUpdatedAtQuery(this, user_id, (v1) -> {
            return maxViewUpdatedAt$lambda$0(r4, v1);
        });
    }

    private static final Object maxViewUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return $mapper.invoke(cursor.getString(0));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$maxViewUpdatedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$maxViewUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03442 extends FunctionReferenceImpl implements Function1<String, MaxViewUpdatedAt> {
        public static final C03442 INSTANCE = new C03442();

        C03442() {
            super(1, MaxViewUpdatedAt.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        private static MaxViewUpdatedAt invoke(String p0) {
            return new MaxViewUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new MaxViewUpdatedAt((String) p1);
        }
    }

    public final Query<Integer> selectWatchLater(int user_id) {
        return new SelectWatchLaterQuery(this, user_id, (v1) -> {
            return selectWatchLater$lambda$0(r4, v1);
        });
    }

    private static final int selectWatchLater$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserWatchLaterAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return ((Number) anime_idAdapter.decode(l)).intValue();
    }

    private <T> Query<T> selectWatchLaterForSync(int user_id, Function2<? super Integer, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectWatchLaterForSyncQuery(this, user_id, (v2) -> {
            return selectWatchLaterForSync$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectWatchLaterForSync$lambda$0(Function2 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserWatchLaterAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        return $mapper.invoke(objDecode, string);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectWatchLaterForSync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectWatchLaterForSync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03552 extends FunctionReferenceImpl implements Function2<Integer, String, SelectWatchLaterForSync> {
        public static final C03552 INSTANCE = new C03552();

        C03552() {
            super(2, SelectWatchLaterForSync.class, "<init>", "<init>(ILjava/lang/String;)V", 0);
        }

        private static SelectWatchLaterForSync invoke(int p0, String p1) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            return new SelectWatchLaterForSync(p0, p1);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            int iIntValue = ((Number) p1).intValue();
            String str = (String) p2;
            Intrinsics.checkNotNullParameter(str, "p1");
            return new SelectWatchLaterForSync(iIntValue, str);
        }
    }

    public final Query<Long> isWatchLater(int anime_id, int user_id) {
        return new IsWatchLaterQuery(this, anime_id, user_id, UserDataQueries::isWatchLater$lambda$0);
    }

    private static final long isWatchLater$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    private <T> Query<T> maxWatchLaterUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new MaxWatchLaterUpdatedAtQuery(this, user_id, (v1) -> {
            return maxWatchLaterUpdatedAt$lambda$0(r4, v1);
        });
    }

    private static final Object maxWatchLaterUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return $mapper.invoke(cursor.getString(0));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$maxWatchLaterUpdatedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$maxWatchLaterUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03452 extends FunctionReferenceImpl implements Function1<String, MaxWatchLaterUpdatedAt> {
        public static final C03452 INSTANCE = new C03452();

        C03452() {
            super(1, MaxWatchLaterUpdatedAt.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        private static MaxWatchLaterUpdatedAt invoke(String p0) {
            return new MaxWatchLaterUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new MaxWatchLaterUpdatedAt((String) p1);
        }
    }

    private <T> Query<T> selectFavoritesWithAnime(int user_id, Function7<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Long, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectFavoritesWithAnimeQuery(this, user_id, (v2) -> {
            return selectFavoritesWithAnime$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectFavoritesWithAnime$lambda$0(Function7 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserFavoriteAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        String string3 = cursor.getString(3);
        String string4 = cursor.getString(4);
        Intrinsics.checkNotNull(string4);
        String string5 = cursor.getString(5);
        Intrinsics.checkNotNull(string5);
        Long l2 = cursor.getLong(6);
        Intrinsics.checkNotNull(l2);
        return $mapper.invoke(objDecode, string, string2, string3, string4, string5, l2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectFavoritesWithAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectFavoritesWithAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03482 extends FunctionReferenceImpl implements Function7<Integer, String, String, String, String, String, Long, SelectFavoritesWithAnime> {
        public static final C03482 INSTANCE = new C03482();

        C03482() {
            super(7, SelectFavoritesWithAnime.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", 0);
        }

        private static SelectFavoritesWithAnime invoke(int p0, String p1, String p2, String p3, String p4, String p5, long p6) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p4, "p4");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new SelectFavoritesWithAnime(p0, p1, p2, p3, p4, p5, p6);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7) {
            String str = (String) p2;
            String str2 = (String) p5;
            String str3 = (String) p6;
            long jLongValue = ((Number) p7).longValue();
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p4");
            Intrinsics.checkNotNullParameter(str3, "p5");
            return new SelectFavoritesWithAnime(((Number) p1).intValue(), str, (String) p3, (String) p4, str2, str3, jLongValue);
        }
    }

    private <T> Query<T> selectWatchingWithAnime(int user_id, Function7<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Long, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectWatchingWithAnimeQuery(this, user_id, (v2) -> {
            return selectWatchingWithAnime$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectWatchingWithAnime$lambda$0(Function7 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserWatchingAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        String string3 = cursor.getString(3);
        String string4 = cursor.getString(4);
        Intrinsics.checkNotNull(string4);
        String string5 = cursor.getString(5);
        Intrinsics.checkNotNull(string5);
        Long l2 = cursor.getLong(6);
        Intrinsics.checkNotNull(l2);
        return $mapper.invoke(objDecode, string, string2, string3, string4, string5, l2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectWatchingWithAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectWatchingWithAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03582 extends FunctionReferenceImpl implements Function7<Integer, String, String, String, String, String, Long, SelectWatchingWithAnime> {
        public static final C03582 INSTANCE = new C03582();

        C03582() {
            super(7, SelectWatchingWithAnime.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", 0);
        }

        private static SelectWatchingWithAnime invoke(int p0, String p1, String p2, String p3, String p4, String p5, long p6) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p4, "p4");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new SelectWatchingWithAnime(p0, p1, p2, p3, p4, p5, p6);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7) {
            String str = (String) p2;
            String str2 = (String) p5;
            String str3 = (String) p6;
            long jLongValue = ((Number) p7).longValue();
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p4");
            Intrinsics.checkNotNullParameter(str3, "p5");
            return new SelectWatchingWithAnime(((Number) p1).intValue(), str, (String) p3, (String) p4, str2, str3, jLongValue);
        }
    }

    private <T> Query<T> selectViewsWithAnime(int user_id, Function7<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Long, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectViewsWithAnimeQuery(this, user_id, (v2) -> {
            return selectViewsWithAnime$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectViewsWithAnime$lambda$0(Function7 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserViewAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        String string3 = cursor.getString(3);
        String string4 = cursor.getString(4);
        Intrinsics.checkNotNull(string4);
        String string5 = cursor.getString(5);
        Intrinsics.checkNotNull(string5);
        Long l2 = cursor.getLong(6);
        Intrinsics.checkNotNull(l2);
        return $mapper.invoke(objDecode, string, string2, string3, string4, string5, l2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectViewsWithAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectViewsWithAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03542 extends FunctionReferenceImpl implements Function7<Integer, String, String, String, String, String, Long, SelectViewsWithAnime> {
        public static final C03542 INSTANCE = new C03542();

        C03542() {
            super(7, SelectViewsWithAnime.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", 0);
        }

        private static SelectViewsWithAnime invoke(int p0, String p1, String p2, String p3, String p4, String p5, long p6) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p4, "p4");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new SelectViewsWithAnime(p0, p1, p2, p3, p4, p5, p6);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7) {
            String str = (String) p2;
            String str2 = (String) p5;
            String str3 = (String) p6;
            long jLongValue = ((Number) p7).longValue();
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p4");
            Intrinsics.checkNotNullParameter(str3, "p5");
            return new SelectViewsWithAnime(((Number) p1).intValue(), str, (String) p3, (String) p4, str2, str3, jLongValue);
        }
    }

    private <T> Query<T> selectWatchLaterWithAnime(int user_id, Function7<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, ? super Long, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectWatchLaterWithAnimeQuery(this, user_id, (v2) -> {
            return selectWatchLaterWithAnime$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectWatchLaterWithAnime$lambda$0(Function7 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.UserWatchLaterAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        String string3 = cursor.getString(3);
        String string4 = cursor.getString(4);
        Intrinsics.checkNotNull(string4);
        String string5 = cursor.getString(5);
        Intrinsics.checkNotNull(string5);
        Long l2 = cursor.getLong(6);
        Intrinsics.checkNotNull(l2);
        return $mapper.invoke(objDecode, string, string2, string3, string4, string5, l2);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectWatchLaterWithAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectWatchLaterWithAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03562 extends FunctionReferenceImpl implements Function7<Integer, String, String, String, String, String, Long, SelectWatchLaterWithAnime> {
        public static final C03562 INSTANCE = new C03562();

        C03562() {
            super(7, SelectWatchLaterWithAnime.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", 0);
        }

        private static SelectWatchLaterWithAnime invoke(int p0, String p1, String p2, String p3, String p4, String p5, long p6) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p4, "p4");
            Intrinsics.checkNotNullParameter(p5, "p5");
            return new SelectWatchLaterWithAnime(p0, p1, p2, p3, p4, p5, p6);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7) {
            String str = (String) p2;
            String str2 = (String) p5;
            String str3 = (String) p6;
            long jLongValue = ((Number) p7).longValue();
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p4");
            Intrinsics.checkNotNullParameter(str3, "p5");
            return new SelectWatchLaterWithAnime(((Number) p1).intValue(), str, (String) p3, (String) p4, str2, str3, jLongValue);
        }
    }

    private <T> Query<T> selectKeepWatchingWithAnime(int userId, Function11<? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super Boolean, ? super String, ? super String, ? super String, ? super String, ? super Integer, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectKeepWatchingWithAnimeQuery(this, userId, (v2) -> {
            return selectKeepWatchingWithAnime$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectKeepWatchingWithAnime$lambda$0(Function11 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Function11 function11 = $mapper;
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = episode_idAdapter.decode(l);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = anime_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = episode_numberAdapter.decode(l3);
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull(l5);
        Boolean bool = cursor.getBoolean(5);
        Intrinsics.checkNotNull(bool);
        String string = cursor.getString(6);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(7);
        Intrinsics.checkNotNull(string2);
        String string3 = cursor.getString(8);
        String string4 = cursor.getString(9);
        Long l6 = cursor.getLong(10);
        if (l6 != null) {
            long it = l6.longValue();
            function11 = function11;
            objDecode = objDecode;
            objDecode2 = objDecode2;
            objDecode3 = objDecode3;
            l4 = l4;
            l5 = l5;
            bool = bool;
            string = string;
            string2 = string2;
            string3 = string3;
            string4 = string4;
            numValueOf = Integer.valueOf(((Number) this$0.EpisodeEntityAdapter.getNumberAdapter().decode(Long.valueOf(it))).intValue());
        } else {
            numValueOf = null;
        }
        return function11.invoke(objDecode, objDecode2, objDecode3, l4, l5, bool, string, string2, string3, string4, numValueOf);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectKeepWatchingWithAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectKeepWatchingWithAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03492 extends FunctionReferenceImpl implements Function11<Integer, Integer, Integer, Long, Long, Boolean, String, String, String, String, Integer, SelectKeepWatchingWithAnime> {
        public static final C03492 INSTANCE = new C03492();

        C03492() {
            super(11, SelectKeepWatchingWithAnime.class, "<init>", "<init>(IIIJJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", 0);
        }

        private static SelectKeepWatchingWithAnime invoke(int p0, int p1, int p2, long p3, long p4, boolean p5, String p6, String p7, String p8, String p9, Integer p10) {
            Intrinsics.checkNotNullParameter(p6, "p6");
            Intrinsics.checkNotNullParameter(p7, "p7");
            return new SelectKeepWatchingWithAnime(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11) {
            String str = (String) p7;
            String str2 = (String) p8;
            Intrinsics.checkNotNullParameter(str, "p6");
            Intrinsics.checkNotNullParameter(str2, "p7");
            return new SelectKeepWatchingWithAnime(((Number) p1).intValue(), ((Number) p2).intValue(), ((Number) p3).intValue(), ((Number) p4).longValue(), ((Number) p5).longValue(), ((Boolean) p6).booleanValue(), str, str2, (String) p9, (String) p10, (Integer) p11);
        }
    }

    private <T> Query<T> selectProgressByEpisode(int episode_id, int user_id, Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super String, ? super Boolean, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectProgressByEpisodeQuery(this, episode_id, user_id, (v2) -> {
            return selectProgressByEpisode$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectProgressByEpisode$lambda$0(Function8 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = episode_idAdapter.decode(l);
        ColumnAdapter<Integer, Long> user_idAdapter = this$0.WatchProgressEntityAdapter.getUser_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = user_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = episode_numberAdapter.decode(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull(l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.checkNotNull(l6);
        String string = cursor.getString(6);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(7);
        Intrinsics.checkNotNull(bool);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, objDecode4, l5, l6, string, bool);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectProgressByEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectProgressByEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03512 extends FunctionReferenceImpl implements Function8<Integer, Integer, Integer, Integer, Long, Long, String, Boolean, WatchProgressEntity> {
        public static final C03512 INSTANCE = new C03512();

        C03512() {
            super(8, WatchProgressEntity.class, "<init>", "<init>(IIIIJJLjava/lang/String;Z)V", 0);
        }

        private static WatchProgressEntity invoke(int p0, int p1, int p2, int p3, long p4, long p5, String p6, boolean p7) {
            Intrinsics.checkNotNullParameter(p6, "p6");
            return new WatchProgressEntity(p0, p1, p2, p3, p4, p5, p6, p7);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            int iIntValue4 = ((Number) p4).intValue();
            long jLongValue = ((Number) p5).longValue();
            long jLongValue2 = ((Number) p6).longValue();
            String str = (String) p7;
            boolean zBooleanValue = ((Boolean) p8).booleanValue();
            Intrinsics.checkNotNullParameter(str, "p6");
            return new WatchProgressEntity(iIntValue, iIntValue2, iIntValue3, iIntValue4, jLongValue, jLongValue2, str, zBooleanValue);
        }
    }

    private <T> Query<T> selectProgressByAnime(int anime_id, int user_id, Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super String, ? super Boolean, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectProgressByAnimeQuery(this, anime_id, user_id, (v2) -> {
            return selectProgressByAnime$lambda$0(r5, r6, v2);
        });
    }

    private static final Object selectProgressByAnime$lambda$0(Function8 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = episode_idAdapter.decode(l);
        ColumnAdapter<Integer, Long> user_idAdapter = this$0.WatchProgressEntityAdapter.getUser_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = user_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = episode_numberAdapter.decode(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull(l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.checkNotNull(l6);
        String string = cursor.getString(6);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(7);
        Intrinsics.checkNotNull(bool);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, objDecode4, l5, l6, string, bool);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectProgressByAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectProgressByAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03502 extends FunctionReferenceImpl implements Function8<Integer, Integer, Integer, Integer, Long, Long, String, Boolean, WatchProgressEntity> {
        public static final C03502 INSTANCE = new C03502();

        C03502() {
            super(8, WatchProgressEntity.class, "<init>", "<init>(IIIIJJLjava/lang/String;Z)V", 0);
        }

        private static WatchProgressEntity invoke(int p0, int p1, int p2, int p3, long p4, long p5, String p6, boolean p7) {
            Intrinsics.checkNotNullParameter(p6, "p6");
            return new WatchProgressEntity(p0, p1, p2, p3, p4, p5, p6, p7);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            int iIntValue4 = ((Number) p4).intValue();
            long jLongValue = ((Number) p5).longValue();
            long jLongValue2 = ((Number) p6).longValue();
            String str = (String) p7;
            boolean zBooleanValue = ((Boolean) p8).booleanValue();
            Intrinsics.checkNotNullParameter(str, "p6");
            return new WatchProgressEntity(iIntValue, iIntValue2, iIntValue3, iIntValue4, jLongValue, jLongValue2, str, zBooleanValue);
        }
    }

    private <T> Query<T> getLatestProgressForSync(int userId, Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super String, ? super Boolean, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new GetLatestProgressForSyncQuery(this, userId, (v2) -> {
            return getLatestProgressForSync$lambda$0(r4, r5, v2);
        });
    }

    private static final Object getLatestProgressForSync$lambda$0(Function8 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = episode_idAdapter.decode(l);
        ColumnAdapter<Integer, Long> user_idAdapter = this$0.WatchProgressEntityAdapter.getUser_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = user_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = episode_numberAdapter.decode(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull(l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.checkNotNull(l6);
        String string = cursor.getString(6);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(7);
        Intrinsics.checkNotNull(bool);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, objDecode4, l5, l6, string, bool);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$getLatestProgressForSync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$getLatestProgressForSync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03412 extends FunctionReferenceImpl implements Function8<Integer, Integer, Integer, Integer, Long, Long, String, Boolean, WatchProgressEntity> {
        public static final C03412 INSTANCE = new C03412();

        C03412() {
            super(8, WatchProgressEntity.class, "<init>", "<init>(IIIIJJLjava/lang/String;Z)V", 0);
        }

        private static WatchProgressEntity invoke(int p0, int p1, int p2, int p3, long p4, long p5, String p6, boolean p7) {
            Intrinsics.checkNotNullParameter(p6, "p6");
            return new WatchProgressEntity(p0, p1, p2, p3, p4, p5, p6, p7);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            int iIntValue4 = ((Number) p4).intValue();
            long jLongValue = ((Number) p5).longValue();
            long jLongValue2 = ((Number) p6).longValue();
            String str = (String) p7;
            boolean zBooleanValue = ((Boolean) p8).booleanValue();
            Intrinsics.checkNotNullParameter(str, "p6");
            return new WatchProgressEntity(iIntValue, iIntValue2, iIntValue3, iIntValue4, jLongValue, jLongValue2, str, zBooleanValue);
        }
    }

    public final Query<Boolean> shouldAutoCompleteAnime(int episodeId, int userId, int animeId) {
        return new ShouldAutoCompleteAnimeQuery(this, episodeId, userId, animeId, UserDataQueries::shouldAutoCompleteAnime$lambda$0);
    }

    private static final boolean shouldAutoCompleteAnime$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Boolean bool = cursor.getBoolean(0);
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    private <T> Query<T> maxProgressUpdatedAt(int user_id, Function1<? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new MaxProgressUpdatedAtQuery(this, user_id, (v1) -> {
            return maxProgressUpdatedAt$lambda$0(r4, v1);
        });
    }

    private static final Object maxProgressUpdatedAt$lambda$0(Function1 $mapper, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return $mapper.invoke(cursor.getString(0));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$maxProgressUpdatedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$maxProgressUpdatedAt$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03432 extends FunctionReferenceImpl implements Function1<String, MaxProgressUpdatedAt> {
        public static final C03432 INSTANCE = new C03432();

        C03432() {
            super(1, MaxProgressUpdatedAt.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        private static MaxProgressUpdatedAt invoke(String p0) {
            return new MaxProgressUpdatedAt(p0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return new MaxProgressUpdatedAt((String) p1);
        }
    }

    public final Query<Boolean> isEpisodeViewed(int episode_id, int user_id) {
        return new IsEpisodeViewedQuery(this, episode_id, user_id, UserDataQueries::isEpisodeViewed$lambda$0);
    }

    private static final boolean isEpisodeViewed$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Boolean bool = cursor.getBoolean(0);
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final Query<Integer> selectViewedEpisodeIds(int anime_id, int user_id) {
        return new SelectViewedEpisodeIdsQuery(this, anime_id, user_id, (v1) -> {
            return selectViewedEpisodeIds$lambda$0(r5, v1);
        });
    }

    private static final int selectViewedEpisodeIds$lambda$0(UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.ViewedEpisodeEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return ((Number) episode_idAdapter.decode(l)).intValue();
    }

    private <T> Query<T> selectSearchedAnimes(long value, Function4<? super Integer, ? super String, ? super String, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new SelectSearchedAnimesQuery(this, value, (v2) -> {
            return selectSearchedAnimes$lambda$0(r4, r5, v2);
        });
    }

    private static final Object selectSearchedAnimes$lambda$0(Function4 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.SearchedAnimeEntityAdapter.getAnime_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = anime_idAdapter.decode(l);
        String string = cursor.getString(1);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNull(string2);
        return $mapper.invoke(objDecode, string, string2, cursor.getString(3));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$selectSearchedAnimes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$selectSearchedAnimes$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class C03522 extends FunctionReferenceImpl implements Function4<Integer, String, String, String, SelectSearchedAnimes> {
        public static final C03522 INSTANCE = new C03522();

        C03522() {
            super(4, SelectSearchedAnimes.class, "<init>", "<init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
        }

        private static SelectSearchedAnimes invoke(int p0, String p1, String p2, String p3) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p2, "p2");
            return new SelectSearchedAnimes(p0, p1, p2, p3);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
            String str = (String) p2;
            String str2 = (String) p3;
            Intrinsics.checkNotNullParameter(str, "p1");
            Intrinsics.checkNotNullParameter(str2, "p2");
            return new SelectSearchedAnimes(((Number) p1).intValue(), str, str2, (String) p4);
        }
    }

    public final Query<Long> countGuestData() {
        return QueryKt.Query(1485148266, new String[]{"WatchProgressEntity", "UserFavorite", "UserWatching", "UserView", "UserWatchLater", "ViewedEpisodeEntity"}, getDriver(), "UserData.sq", "countGuestData", "SELECT (\n    (SELECT COUNT(*) FROM WatchProgressEntity WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM UserFavorite WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM UserWatching WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM UserView WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM UserWatchLater WHERE user_id = 0) +\n    (SELECT COUNT(*) FROM ViewedEpisodeEntity WHERE user_id = 0)\n)", UserDataQueries::countGuestData$lambda$0);
    }

    private static final long countGuestData$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final Query<Long> countGuestFavorites() {
        return QueryKt.Query(1376207255, new String[]{"UserFavorite"}, getDriver(), "UserData.sq", "countGuestFavorites", "SELECT COUNT(*) FROM UserFavorite WHERE user_id = 0", UserDataQueries::countGuestFavorites$lambda$0);
    }

    private static final long countGuestFavorites$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final Query<Long> countGuestWatching() {
        return QueryKt.Query(924233075, new String[]{"UserWatching"}, getDriver(), "UserData.sq", "countGuestWatching", "SELECT COUNT(*) FROM UserWatching WHERE user_id = 0", UserDataQueries::countGuestWatching$lambda$0);
    }

    private static final long countGuestWatching$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final Query<Long> countGuestViews() {
        return QueryKt.Query(-1188195922, new String[]{"UserView"}, getDriver(), "UserData.sq", "countGuestViews", "SELECT COUNT(*) FROM UserView WHERE user_id = 0", UserDataQueries::countGuestViews$lambda$0);
    }

    private static final long countGuestViews$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final Query<Long> countGuestWatchLater() {
        return QueryKt.Query(-897398851, new String[]{"UserWatchLater"}, getDriver(), "UserData.sq", "countGuestWatchLater", "SELECT COUNT(*) FROM UserWatchLater WHERE user_id = 0", UserDataQueries::countGuestWatchLater$lambda$0);
    }

    private static final long countGuestWatchLater$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final Query<Long> countGuestProgress() {
        return QueryKt.Query(-622001427, new String[]{"WatchProgressEntity"}, getDriver(), "UserData.sq", "countGuestProgress", "SELECT COUNT(*) FROM WatchProgressEntity WHERE user_id = 0", UserDataQueries::countGuestProgress$lambda$0);
    }

    private static final long countGuestProgress$lambda$0(SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    private <T> Query<T> getAllProgress(int user_id, Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Long, ? super Long, ? super String, ? super Boolean, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new GetAllProgressQuery(this, user_id, (v2) -> {
            return getAllProgress$lambda$0(r4, r5, v2);
        });
    }

    private static final Object getAllProgress$lambda$0(Function8 $mapper, UserDataQueries this$0, SqlCursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ColumnAdapter<Integer, Long> episode_idAdapter = this$0.WatchProgressEntityAdapter.getEpisode_idAdapter();
        Long l = cursor.getLong(0);
        Intrinsics.checkNotNull(l);
        Object objDecode = episode_idAdapter.decode(l);
        ColumnAdapter<Integer, Long> user_idAdapter = this$0.WatchProgressEntityAdapter.getUser_idAdapter();
        Long l2 = cursor.getLong(1);
        Intrinsics.checkNotNull(l2);
        Object objDecode2 = user_idAdapter.decode(l2);
        ColumnAdapter<Integer, Long> anime_idAdapter = this$0.WatchProgressEntityAdapter.getAnime_idAdapter();
        Long l3 = cursor.getLong(2);
        Intrinsics.checkNotNull(l3);
        Object objDecode3 = anime_idAdapter.decode(l3);
        ColumnAdapter<Integer, Long> episode_numberAdapter = this$0.WatchProgressEntityAdapter.getEpisode_numberAdapter();
        Long l4 = cursor.getLong(3);
        Intrinsics.checkNotNull(l4);
        Object objDecode4 = episode_numberAdapter.decode(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.checkNotNull(l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.checkNotNull(l6);
        String string = cursor.getString(6);
        Intrinsics.checkNotNull(string);
        Boolean bool = cursor.getBoolean(7);
        Intrinsics.checkNotNull(bool);
        return $mapper.invoke(objDecode, objDecode2, objDecode3, objDecode4, l5, l6, string, bool);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.db.UserDataQueries$getAllProgress$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$getAllProgress$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function8<Integer, Integer, Integer, Integer, Long, Long, String, Boolean, WatchProgressEntity> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(8, WatchProgressEntity.class, "<init>", "<init>(IIIIJJLjava/lang/String;Z)V", 0);
        }

        private static WatchProgressEntity invoke(int p0, int p1, int p2, int p3, long p4, long p5, String p6, boolean p7) {
            Intrinsics.checkNotNullParameter(p6, "p6");
            return new WatchProgressEntity(p0, p1, p2, p3, p4, p5, p6, p7);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8) {
            int iIntValue = ((Number) p1).intValue();
            int iIntValue2 = ((Number) p2).intValue();
            int iIntValue3 = ((Number) p3).intValue();
            int iIntValue4 = ((Number) p4).intValue();
            long jLongValue = ((Number) p5).longValue();
            long jLongValue2 = ((Number) p6).longValue();
            String str = (String) p7;
            boolean zBooleanValue = ((Boolean) p8).booleanValue();
            Intrinsics.checkNotNullParameter(str, "p6");
            return new WatchProgressEntity(iIntValue, iIntValue2, iIntValue3, iIntValue4, jLongValue, jLongValue2, str, zBooleanValue);
        }
    }

    public final QueryResult<Long> insertFavorite(int anime_id, int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1338424692, "INSERT OR REPLACE INTO UserFavorite(anime_id, user_id, updated_at) VALUES (?, ?, ?)", 3, (v4) -> {
            return insertFavorite$lambda$0(r4, r5, r6, r7, v4);
        });
        notifyQueries(-1338424692, UserDataQueries::insertFavorite$lambda$1);
        return queryResultExecute;
    }

    private static final Unit insertFavorite$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserFavoriteAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(2, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit insertFavorite$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserFavorite");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteFavorite(int anime_id, int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-419564674, "DELETE FROM UserFavorite WHERE anime_id = ? AND user_id = ?", 2, (v3) -> {
            return deleteFavorite$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(-419564674, UserDataQueries::deleteFavorite$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteFavorite$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserFavoriteAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteFavorite$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserFavorite");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteAllFavoritesForUser(int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-1133699460, "DELETE FROM UserFavorite WHERE user_id = ?", 1, (v2) -> {
            return deleteAllFavoritesForUser$lambda$0(r4, r5, v2);
        });
        notifyQueries(-1133699460, UserDataQueries::deleteAllFavoritesForUser$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteAllFavoritesForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllFavoritesForUser$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserFavorite");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> insertWatching(int anime_id, int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1844058717, "INSERT OR REPLACE INTO UserWatching(anime_id, user_id, updated_at) VALUES (?, ?, ?)", 3, (v4) -> {
            return insertWatching$lambda$0(r4, r5, r6, r7, v4);
        });
        notifyQueries(-1844058717, UserDataQueries::insertWatching$lambda$1);
        return queryResultExecute;
    }

    private static final Unit insertWatching$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserWatchingAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(2, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit insertWatching$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatching");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteWatching(int anime_id, int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-925198699, "DELETE FROM UserWatching WHERE anime_id = ? AND user_id = ?", 2, (v3) -> {
            return deleteWatching$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(-925198699, UserDataQueries::deleteWatching$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteWatching$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserWatchingAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteWatching$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatching");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteAllWatchingForUser(int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(987679618, "DELETE FROM UserWatching WHERE user_id = ?", 1, (v2) -> {
            return deleteAllWatchingForUser$lambda$0(r4, r5, v2);
        });
        notifyQueries(987679618, UserDataQueries::deleteAllWatchingForUser$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteAllWatchingForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllWatchingForUser$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatching");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> insertView(int anime_id, int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(785427349, "INSERT OR REPLACE INTO UserView(anime_id, user_id, updated_at) VALUES (?, ?, ?)", 3, (v4) -> {
            return insertView$lambda$0(r4, r5, r6, r7, v4);
        });
        notifyQueries(785427349, UserDataQueries::insertView$lambda$1);
        return queryResultExecute;
    }

    private static final Unit insertView$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserViewAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(2, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit insertView$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserView");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteView(int anime_id, int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(1583850887, "DELETE FROM UserView WHERE anime_id = ? AND user_id = ?", 2, (v3) -> {
            return deleteView$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(1583850887, UserDataQueries::deleteView$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteView$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserViewAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteView$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserView");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteAllViewsForUser(int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(189832709, "DELETE FROM UserView WHERE user_id = ?", 1, (v2) -> {
            return deleteAllViewsForUser$lambda$0(r4, r5, v2);
        });
        notifyQueries(189832709, UserDataQueries::deleteAllViewsForUser$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteAllViewsForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllViewsForUser$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserView");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> insertWatchLater(int anime_id, int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(1653912557, "INSERT OR REPLACE INTO UserWatchLater(anime_id, user_id, updated_at) VALUES (?, ?, ?)", 3, (v4) -> {
            return insertWatchLater$lambda$0(r4, r5, r6, r7, v4);
        });
        notifyQueries(1653912557, UserDataQueries::insertWatchLater$lambda$1);
        return queryResultExecute;
    }

    private static final Unit insertWatchLater$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(2, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit insertWatchLater$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatchLater");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteWatchLater(int anime_id, int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-84873121, "DELETE FROM UserWatchLater WHERE anime_id = ? AND user_id = ?", 2, (v3) -> {
            return deleteWatchLater$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(-84873121, UserDataQueries::deleteWatchLater$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteWatchLater$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteWatchLater$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatchLater");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteAllWatchLaterForUser(int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(939220408, "DELETE FROM UserWatchLater WHERE user_id = ?", 1, (v2) -> {
            return deleteAllWatchLaterForUser$lambda$0(r4, r5, v2);
        });
        notifyQueries(939220408, UserDataQueries::deleteAllWatchLaterForUser$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteAllWatchLaterForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllWatchLaterForUser$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatchLater");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteAnimeProgressBefore(int animeId, int userId, String deletedAt) {
        Intrinsics.checkNotNullParameter(deletedAt, "deletedAt");
        QueryResult<Long> queryResultExecute = getDriver().execute(845446782, "DELETE FROM WatchProgressEntity WHERE anime_id = ? AND user_id = ?\nAND COALESCE(julianday(updated_at), 0) <= julianday(?)", 3, (v4) -> {
            return deleteAnimeProgressBefore$lambda$0(r4, r5, r6, r7, v4);
        });
        notifyQueries(845446782, UserDataQueries::deleteAnimeProgressBefore$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteAnimeProgressBefore$lambda$0(UserDataQueries this$0, int $animeId, int $userId, String $deletedAt, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf($animeId)));
        $this$execute.bindLong(1, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($userId)));
        $this$execute.bindString(2, $deletedAt);
        return Unit.INSTANCE;
    }

    private static final Unit deleteAnimeProgressBefore$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("WatchProgressEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> upsertProgress(int episode_id, int user_id, int anime_id, int episode_number, long position_ms, long duration_ms, boolean completed, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(-1453868141, "INSERT OR REPLACE INTO WatchProgressEntity(\n    episode_id, user_id, anime_id, episode_number, position_ms, duration_ms, completed, updated_at\n)\nVALUES (?, ?, ?, ?, ?, ?, ?, ?)", 8, (v9) -> {
            return upsertProgress$lambda$0(r4, r5, r6, r7, r8, r9, r10, r11, r12, v9);
        });
        notifyQueries(-1453868141, UserDataQueries::upsertProgress$lambda$1);
        return queryResultExecute;
    }

    private static final Unit upsertProgress$lambda$0(UserDataQueries this$0, int $episode_id, int $user_id, int $anime_id, int $episode_number, long $position_ms, long $duration_ms, boolean $completed, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf($episode_id)));
        $this$execute.bindLong(1, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindLong(2, (Long) this$0.WatchProgressEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(3, (Long) this$0.WatchProgressEntityAdapter.getEpisode_numberAdapter().encode(Integer.valueOf($episode_number)));
        $this$execute.bindLong(4, Long.valueOf($position_ms));
        $this$execute.bindLong(5, Long.valueOf($duration_ms));
        $this$execute.bindBoolean(6, Boolean.valueOf($completed));
        $this$execute.bindString(7, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit upsertProgress$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("WatchProgressEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteProgressByEpisode(int episode_id, int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(941842005, "DELETE FROM WatchProgressEntity WHERE episode_id = ? AND user_id = ?", 2, (v3) -> {
            return deleteProgressByEpisode$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(941842005, UserDataQueries::deleteProgressByEpisode$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteProgressByEpisode$lambda$0(UserDataQueries this$0, int $episode_id, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf($episode_id)));
        $this$execute.bindLong(1, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteProgressByEpisode$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("WatchProgressEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteProgressByAnime(int anime_id, int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(243035982, "DELETE FROM WatchProgressEntity WHERE anime_id = ? AND user_id = ?", 2, (v3) -> {
            return deleteProgressByAnime$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(243035982, UserDataQueries::deleteProgressByAnime$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteProgressByAnime$lambda$0(UserDataQueries this$0, int $anime_id, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindLong(1, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteProgressByAnime$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("WatchProgressEntity");
        return Unit.INSTANCE;
    }

    private QueryResult<Long> deleteAllProgressForUser(int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-8505144, "DELETE FROM WatchProgressEntity WHERE user_id = ?", 1, (v2) -> {
            return deleteAllProgressForUser$lambda$0(r4, r5, v2);
        });
        notifyQueries(-8505144, UserDataQueries::deleteAllProgressForUser$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteAllProgressForUser$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteAllProgressForUser$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("WatchProgressEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> markEpisodeViewed(int episode_id, int user_id, int anime_id, String viewed_at) {
        Intrinsics.checkNotNullParameter(viewed_at, "viewed_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(1046154139, "INSERT OR REPLACE INTO ViewedEpisodeEntity(episode_id, user_id, anime_id, viewed_at) VALUES (?, ?, ?, ?)", 4, (v5) -> {
            return markEpisodeViewed$lambda$0(r4, r5, r6, r7, r8, v5);
        });
        notifyQueries(1046154139, UserDataQueries::markEpisodeViewed$lambda$1);
        return queryResultExecute;
    }

    private static final Unit markEpisodeViewed$lambda$0(UserDataQueries this$0, int $episode_id, int $user_id, int $anime_id, String $viewed_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.ViewedEpisodeEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf($episode_id)));
        $this$execute.bindLong(1, (Long) this$0.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindLong(2, (Long) this$0.ViewedEpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        $this$execute.bindString(3, $viewed_at);
        return Unit.INSTANCE;
    }

    private static final Unit markEpisodeViewed$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("ViewedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> unmarkEpisodeViewed(int episode_id, int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(942711778, "DELETE FROM ViewedEpisodeEntity WHERE episode_id = ? AND user_id = ?", 2, (v3) -> {
            return unmarkEpisodeViewed$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(942711778, UserDataQueries::unmarkEpisodeViewed$lambda$1);
        return queryResultExecute;
    }

    private static final Unit unmarkEpisodeViewed$lambda$0(UserDataQueries this$0, int $episode_id, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.ViewedEpisodeEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf($episode_id)));
        $this$execute.bindLong(1, (Long) this$0.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit unmarkEpisodeViewed$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("ViewedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> insertSearchedAnime(Integer anime_id, String visited_at) {
        Intrinsics.checkNotNullParameter(visited_at, "visited_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(-866150019, "INSERT OR REPLACE INTO SearchedAnimeEntity(anime_id, visited_at) VALUES (?, ?)", 2, (v3) -> {
            return insertSearchedAnime$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(-866150019, UserDataQueries::insertSearchedAnime$lambda$1);
        return queryResultExecute;
    }

    private static final Unit insertSearchedAnime$lambda$0(Integer $anime_id, String $visited_at, UserDataQueries this$0, SqlPreparedStatement $this$execute) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        SqlPreparedStatement sqlPreparedStatement = $this$execute;
        int i = 0;
        if ($anime_id != null) {
            int it = $anime_id.intValue();
            sqlPreparedStatement = sqlPreparedStatement;
            i = 0;
            lValueOf = Long.valueOf(((Number) this$0.SearchedAnimeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(it))).longValue());
        } else {
            lValueOf = null;
        }
        sqlPreparedStatement.bindLong(i, lValueOf);
        $this$execute.bindString(1, $visited_at);
        return Unit.INSTANCE;
    }

    private static final Unit insertSearchedAnime$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("SearchedAnimeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteSearchedAnime(int anime_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(570273739, "DELETE FROM SearchedAnimeEntity WHERE anime_id = ?", 1, (v2) -> {
            return deleteSearchedAnime$lambda$0(r4, r5, v2);
        });
        notifyQueries(570273739, UserDataQueries::deleteSearchedAnime$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteSearchedAnime$lambda$0(UserDataQueries this$0, int $anime_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.SearchedAnimeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf($anime_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteSearchedAnime$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("SearchedAnimeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> clearSearchedAnimes() {
        QueryResult<Long> queryResultExecute$default = SqlDriver.DefaultImpls.execute$default(getDriver(), -588135268, "DELETE FROM SearchedAnimeEntity", 0, (Function1) null, 8, (Object) null);
        notifyQueries(-588135268, UserDataQueries::clearSearchedAnimes$lambda$0);
        return queryResultExecute$default;
    }

    private static final Unit clearSearchedAnimes$lambda$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("SearchedAnimeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> trimSearchedAnimes() {
        QueryResult<Long> queryResultExecute$default = SqlDriver.DefaultImpls.execute$default(getDriver(), -732060161, "DELETE FROM SearchedAnimeEntity WHERE anime_id NOT IN (\n    SELECT anime_id FROM SearchedAnimeEntity ORDER BY visited_at DESC LIMIT 30\n)", 0, (Function1) null, 8, (Object) null);
        notifyQueries(-732060161, UserDataQueries::trimSearchedAnimes$lambda$0);
        return queryResultExecute$default;
    }

    private static final Unit trimSearchedAnimes$lambda$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("SearchedAnimeEntity");
        return Unit.INSTANCE;
    }

    private QueryResult<Long> deleteGuestConflictsProgress(int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-26495080, "DELETE FROM WatchProgressEntity WHERE user_id = 0\n    AND episode_id IN (SELECT episode_id FROM WatchProgressEntity WHERE user_id = ?)", 1, (v2) -> {
            return deleteGuestConflictsProgress$lambda$0(r4, r5, v2);
        });
        notifyQueries(-26495080, UserDataQueries::deleteGuestConflictsProgress$lambda$1);
        return queryResultExecute;
    }

    private static final Unit deleteGuestConflictsProgress$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit deleteGuestConflictsProgress$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("WatchProgressEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> migrateFavorites(int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(692229699, "INSERT OR IGNORE INTO UserFavorite (anime_id, user_id, updated_at)\nSELECT anime_id, ?, ? FROM UserFavorite WHERE user_id = 0", 2, (v3) -> {
            return migrateFavorites$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(692229699, UserDataQueries::migrateFavorites$lambda$1);
        return queryResultExecute;
    }

    private static final Unit migrateFavorites$lambda$0(UserDataQueries this$0, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(1, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit migrateFavorites$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserFavorite");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> migrateWatching(int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(1040716615, "INSERT OR IGNORE INTO UserWatching (anime_id, user_id, updated_at)\nSELECT anime_id, ?, ? FROM UserWatching WHERE user_id = 0", 2, (v3) -> {
            return migrateWatching$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(1040716615, UserDataQueries::migrateWatching$lambda$1);
        return queryResultExecute;
    }

    private static final Unit migrateWatching$lambda$0(UserDataQueries this$0, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(1, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit migrateWatching$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatching");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> migrateViews(int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(977673306, "INSERT OR IGNORE INTO UserView (anime_id, user_id, updated_at)\nSELECT anime_id, ?, ? FROM UserView WHERE user_id = 0", 2, (v3) -> {
            return migrateViews$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(977673306, UserDataQueries::migrateViews$lambda$1);
        return queryResultExecute;
    }

    private static final Unit migrateViews$lambda$0(UserDataQueries this$0, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(1, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit migrateViews$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserView");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> migrateWatchLater(int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(-625866607, "INSERT OR IGNORE INTO UserWatchLater (anime_id, user_id, updated_at)\nSELECT anime_id, ?, ? FROM UserWatchLater WHERE user_id = 0", 2, (v3) -> {
            return migrateWatchLater$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(-625866607, UserDataQueries::migrateWatchLater$lambda$1);
        return queryResultExecute;
    }

    private static final Unit migrateWatchLater$lambda$0(UserDataQueries this$0, int $user_id, String $updated_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(1, $updated_at);
        return Unit.INSTANCE;
    }

    private static final Unit migrateWatchLater$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatchLater");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> migrateProgress(int user_id) {
        QueryResult<Long> queryResultExecute = getDriver().execute(-505517887, "INSERT OR IGNORE INTO WatchProgressEntity (\n    episode_id, user_id, anime_id, episode_number, position_ms, duration_ms, completed, updated_at\n)\nSELECT episode_id, ?, anime_id, episode_number, position_ms, duration_ms, completed, updated_at\nFROM WatchProgressEntity WHERE user_id = 0", 1, (v2) -> {
            return migrateProgress$lambda$0(r4, r5, v2);
        });
        notifyQueries(-505517887, UserDataQueries::migrateProgress$lambda$1);
        return queryResultExecute;
    }

    private static final Unit migrateProgress$lambda$0(UserDataQueries this$0, int $user_id, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        return Unit.INSTANCE;
    }

    private static final Unit migrateProgress$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("WatchProgressEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> migrateViewedEpisodes(int user_id, String viewed_at) {
        Intrinsics.checkNotNullParameter(viewed_at, "viewed_at");
        QueryResult<Long> queryResultExecute = getDriver().execute(1266858896, "INSERT OR IGNORE INTO ViewedEpisodeEntity (episode_id, user_id, anime_id, viewed_at)\nSELECT episode_id, ?, anime_id, ? FROM ViewedEpisodeEntity WHERE user_id = 0", 2, (v3) -> {
            return migrateViewedEpisodes$lambda$0(r4, r5, r6, v3);
        });
        notifyQueries(1266858896, UserDataQueries::migrateViewedEpisodes$lambda$1);
        return queryResultExecute;
    }

    private static final Unit migrateViewedEpisodes$lambda$0(UserDataQueries this$0, int $user_id, String $viewed_at, SqlPreparedStatement $this$execute) {
        Intrinsics.checkNotNullParameter($this$execute, "$this$execute");
        $this$execute.bindLong(0, (Long) this$0.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode(Integer.valueOf($user_id)));
        $this$execute.bindString(1, $viewed_at);
        return Unit.INSTANCE;
    }

    private static final Unit migrateViewedEpisodes$lambda$1(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("ViewedEpisodeEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteGuestFavorite() {
        QueryResult<Long> queryResultExecute$default = SqlDriver.DefaultImpls.execute$default(getDriver(), 287028978, "DELETE FROM UserFavorite WHERE user_id = 0", 0, (Function1) null, 8, (Object) null);
        notifyQueries(287028978, UserDataQueries::deleteGuestFavorite$lambda$0);
        return queryResultExecute$default;
    }

    private static final Unit deleteGuestFavorite$lambda$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserFavorite");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteGuestWatching() {
        QueryResult<Long> queryResultExecute$default = SqlDriver.DefaultImpls.execute$default(getDriver(), -218605047, "DELETE FROM UserWatching WHERE user_id = 0", 0, (Function1) null, 8, (Object) null);
        notifyQueries(-218605047, UserDataQueries::deleteGuestWatching$lambda$0);
        return queryResultExecute$default;
    }

    private static final Unit deleteGuestWatching$lambda$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatching");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteGuestView() {
        QueryResult<Long> queryResultExecute$default = SqlDriver.DefaultImpls.execute$default(getDriver(), 775504635, "DELETE FROM UserView WHERE user_id = 0", 0, (Function1) null, 8, (Object) null);
        notifyQueries(775504635, UserDataQueries::deleteGuestView$lambda$0);
        return queryResultExecute$default;
    }

    private static final Unit deleteGuestView$lambda$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserView");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteGuestWatchLater() {
        QueryResult<Long> queryResultExecute$default = SqlDriver.DefaultImpls.execute$default(getDriver(), 346793683, "DELETE FROM UserWatchLater WHERE user_id = 0", 0, (Function1) null, 8, (Object) null);
        notifyQueries(346793683, UserDataQueries::deleteGuestWatchLater$lambda$0);
        return queryResultExecute$default;
    }

    private static final Unit deleteGuestWatchLater$lambda$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("UserWatchLater");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteGuestProgress() {
        QueryResult<Long> queryResultExecute$default = SqlDriver.DefaultImpls.execute$default(getDriver(), -1764839549, "DELETE FROM WatchProgressEntity WHERE user_id = 0", 0, (Function1) null, 8, (Object) null);
        notifyQueries(-1764839549, UserDataQueries::deleteGuestProgress$lambda$0);
        return queryResultExecute$default;
    }

    private static final Unit deleteGuestProgress$lambda$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("WatchProgressEntity");
        return Unit.INSTANCE;
    }

    public final QueryResult<Long> deleteGuestViewed() {
        QueryResult<Long> queryResultExecute$default = SqlDriver.DefaultImpls.execute$default(getDriver(), -2064352038, "DELETE FROM ViewedEpisodeEntity WHERE user_id = 0", 0, (Function1) null, 8, (Object) null);
        notifyQueries(-2064352038, UserDataQueries::deleteGuestViewed$lambda$0);
        return queryResultExecute$default;
    }

    private static final Unit deleteGuestViewed$lambda$0(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("ViewedEpisodeEntity");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$HasAnyLocalListsQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B;\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019\"\u0004\b\u0001\u0010\u001a2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u00190\nH\u0016J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$HasAnyLocalListsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "user_id_", "user_id__", "user_id___", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IIIILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "getUser_id_", "getUser_id__", "getUser_id___", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class HasAnyLocalListsQuery<T> extends Query<T> {
        private final int user_id;
        private final int user_id_;
        private final int user_id__;
        private final int user_id___;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HasAnyLocalListsQuery(UserDataQueries this$0, int user_id, int user_id_, int user_id__, int user_id___, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
            this.user_id_ = user_id_;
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

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserFavorite", "UserWatching", "UserView", "UserWatchLater"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserFavorite", "UserWatching", "UserView", "UserWatchLater"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-2083572013, "SELECT (\n    (SELECT COUNT(*) FROM UserFavorite WHERE user_id = ?) +\n    (SELECT COUNT(*) FROM UserWatching WHERE user_id = ?) +\n    (SELECT COUNT(*) FROM UserView WHERE user_id = ?) +\n    (SELECT COUNT(*) FROM UserWatchLater WHERE user_id = ?)\n)", mapper, 4, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, HasAnyLocalListsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id_)));
            $this$executeQuery.bindLong(2, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id__)));
            $this$executeQuery.bindLong(3, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id___)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:hasAnyLocalLists";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectFavoritesQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectFavoritesQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserFavorite"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserFavorite"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1447462780, "SELECT anime_id FROM UserFavorite WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectFavoritesQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectFavorites";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesForSyncQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectFavoritesForSyncQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectFavoritesForSyncQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserFavorite"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserFavorite"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-65613344, "SELECT anime_id, updated_at FROM UserFavorite WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectFavoritesForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectFavoritesForSync";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$IsFavoriteQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsFavoriteQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsFavoriteQuery<T> extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsFavoriteQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = anime_id;
            this.user_id = user_id;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserFavorite"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserFavorite"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(76722045, "SELECT COUNT(*) FROM UserFavorite WHERE anime_id = ? AND user_id = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, IsFavoriteQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserFavoriteAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.anime_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:isFavorite";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxFavoriteUpdatedAtQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxFavoriteUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxFavoriteUpdatedAtQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaxFavoriteUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserFavorite"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserFavorite"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-2061776667, "SELECT MAX(updated_at) FROM UserFavorite WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxFavoriteUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:maxFavoriteUpdatedAt";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchingQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectWatchingQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatching"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatching"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(2080072934, "SELECT anime_id FROM UserWatching WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchingQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectWatching";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFollowedAnimeIdsQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFollowedAnimeIdsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "userId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectFollowedAnimeIdsQuery<T> extends Query<T> {
        private final int userId;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectFollowedAnimeIdsQuery(UserDataQueries this$0, int userId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.userId = userId;
        }

        private int getUserId() {
            return this.userId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatching", "UserWatchLater"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatching", "UserWatchLater"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(1614865159, "SELECT anime_id FROM UserWatching WHERE user_id = ?\nUNION\nSELECT anime_id FROM UserWatchLater WHERE user_id = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectFollowedAnimeIdsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            long userId_ = ((Number) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.userId))).longValue();
            $this$executeQuery.bindLong(0, Long.valueOf(userId_));
            $this$executeQuery.bindLong(1, Long.valueOf(userId_));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectFollowedAnimeIds";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingForSyncQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchingForSyncQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectWatchingForSyncQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatching"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatching"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1471769794, "SELECT anime_id, updated_at FROM UserWatching WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchingForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectWatchingForSync";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$IsWatchingQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsWatchingQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsWatchingQuery<T> extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsWatchingQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = anime_id;
            this.user_id = user_id;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatching"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatching"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-428911980, "SELECT COUNT(*) FROM UserWatching WHERE anime_id = ? AND user_id = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, IsWatchingQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchingAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.anime_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:isWatching";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxWatchingUpdatedAtQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxWatchingUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxWatchingUpdatedAtQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaxWatchingUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatching"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatching"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1335906386, "SELECT MAX(updated_at) FROM UserWatching WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxWatchingUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:maxWatchingUpdatedAt";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectViewsQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectViewsQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserView"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserView"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1102952677, "SELECT anime_id FROM UserView WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectViewsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectViews";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsForSyncQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectViewsForSyncQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectViewsForSyncQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserView"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserView"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1233405079, "SELECT anime_id, updated_at FROM UserView WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectViewsForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectViewsForSync";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$IsViewQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsViewQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsViewQuery<T> extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsViewQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = anime_id;
            this.user_id = user_id;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserView"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserView"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1451214586, "SELECT COUNT(*) FROM UserView WHERE anime_id = ? AND user_id = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, IsViewQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserViewAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.anime_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:isView";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxViewUpdatedAtQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxViewUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxViewUpdatedAtQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaxViewUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserView"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserView"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-346565764, "SELECT MAX(updated_at) FROM UserView WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxViewUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:maxViewUpdatedAt";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchLaterQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectWatchLaterQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatchLater"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatchLater"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(1763143280, "SELECT anime_id FROM UserWatchLater WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchLaterQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectWatchLater";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterForSyncQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchLaterForSyncQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectWatchLaterForSyncQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatchLater"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatchLater"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-308241804, "SELECT anime_id, updated_at FROM UserWatchLater WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchLaterForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectWatchLaterForSync";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$IsWatchLaterQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsWatchLaterQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsWatchLaterQuery<T> extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsWatchLaterQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = anime_id;
            this.user_id = user_id;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatchLater"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatchLater"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(105293982, "SELECT COUNT(*) FROM UserWatchLater WHERE anime_id = ? AND user_id = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, IsWatchLaterQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.anime_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:isWatchLater";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxWatchLaterUpdatedAtQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxWatchLaterUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxWatchLaterUpdatedAtQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaxWatchLaterUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatchLater"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatchLater"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(288911332, "SELECT MAX(updated_at) FROM UserWatchLater WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxWatchLaterUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:maxWatchLaterUpdatedAt";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesWithAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectFavoritesWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectFavoritesWithAnimeQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectFavoritesWithAnimeQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserFavorite", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserFavorite", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(1165715242, "SELECT f.anime_id, a.name AS anime_name, a.name_alternative AS anime_name_alternative,\n       a.poster AS anime_poster, f.updated_at,\n       a.type AS anime_type,\n       (SELECT COUNT(*) FROM EpisodeEntity e WHERE e.anime_id = f.anime_id) AS episode_count\nFROM UserFavorite f\nINNER JOIN AnimeEntity a ON a.id = f.anime_id\nWHERE f.user_id = ?\nORDER BY f.updated_at DESC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectFavoritesWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserFavoriteAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectFavoritesWithAnime";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingWithAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchingWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchingWithAnimeQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectWatchingWithAnimeQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatching", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatching", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1530902264, "SELECT w.anime_id, a.name AS anime_name, a.name_alternative AS anime_name_alternative,\n       a.poster AS anime_poster, w.updated_at,\n       a.type AS anime_type,\n       (SELECT COUNT(*) FROM EpisodeEntity e WHERE e.anime_id = w.anime_id) AS episode_count\nFROM UserWatching w\nINNER JOIN AnimeEntity a ON a.id = w.anime_id\nWHERE w.user_id = ?\nORDER BY COALESCE(julianday(w.updated_at), 0) DESC, w.rowid DESC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchingWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectWatchingWithAnime";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsWithAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewsWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectViewsWithAnimeQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectViewsWithAnimeQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserView", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserView", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-95677837, "SELECT v.anime_id, a.name AS anime_name, a.name_alternative AS anime_name_alternative,\n       a.poster AS anime_poster, v.updated_at,\n       a.type AS anime_type,\n       (SELECT COUNT(*) FROM EpisodeEntity e WHERE e.anime_id = v.anime_id) AS episode_count\nFROM UserView v\nINNER JOIN AnimeEntity a ON a.id = v.anime_id\nWHERE v.user_id = ?\nORDER BY v.updated_at DESC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectViewsWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserViewAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectViewsWithAnime";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterWithAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectWatchLaterWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectWatchLaterWithAnimeQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectWatchLaterWithAnimeQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatchLater", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatchLater", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-72000834, "SELECT wl.anime_id, a.name AS anime_name, a.name_alternative AS anime_name_alternative,\n       a.poster AS anime_poster, wl.updated_at,\n       a.type AS anime_type,\n       (SELECT COUNT(*) FROM EpisodeEntity e WHERE e.anime_id = wl.anime_id) AS episode_count\nFROM UserWatchLater wl\nINNER JOIN AnimeEntity a ON a.id = wl.anime_id\nWHERE wl.user_id = ?\nORDER BY wl.updated_at DESC", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectWatchLaterWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.UserWatchLaterAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectWatchLaterWithAnime";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectKeepWatchingWithAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectKeepWatchingWithAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "userId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectKeepWatchingWithAnimeQuery<T> extends Query<T> {
        private final int userId;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectKeepWatchingWithAnimeQuery(UserDataQueries this$0, int userId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.userId = userId;
        }

        private int getUserId() {
            return this.userId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"WatchProgressEntity", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"WatchProgressEntity", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1029580413, "WITH latest_time AS (\n    SELECT anime_id, MAX(COALESCE(julianday(updated_at), 0)) AS newest\n    FROM WatchProgressEntity\n    WHERE user_id = ?\n    GROUP BY anime_id\n),\nlatest_rows AS (\n    SELECT w.anime_id, MAX(w.rowid) AS row_id\n    FROM WatchProgressEntity w\n    INNER JOIN latest_time t ON t.anime_id = w.anime_id\n        AND COALESCE(julianday(w.updated_at), 0) = t.newest\n    WHERE w.user_id = ?\n    GROUP BY w.anime_id\n)\nSELECT w.episode_id, w.anime_id, w.episode_number, w.position_ms, w.duration_ms, w.completed, w.updated_at,\n       a.name AS anime_name, a.poster AS anime_poster, a.banner AS anime_banner,\n       (SELECT MIN(e.number) FROM EpisodeEntity e\n        WHERE e.anime_id = w.anime_id AND e.number > w.episode_number) AS next_episode_number\nFROM WatchProgressEntity w\nINNER JOIN AnimeEntity a ON a.id = w.anime_id\nWHERE w.user_id = ?\nAND w.rowid IN (SELECT row_id FROM latest_rows)\nAND (w.position_ms >= 1 OR w.completed = 1)\nAND (w.completed = 0 OR COALESCE(a.status, -1) <> 0 OR NOT EXISTS (\n    SELECT 1 FROM EpisodeEntity played\n    WHERE played.id = w.episode_id AND played.anime_id = w.anime_id\n      AND NOT EXISTS (SELECT 1 FROM EpisodeEntity later\n                      WHERE later.anime_id = played.anime_id AND later.number > played.number)\n))\nORDER BY COALESCE(julianday(w.updated_at), 0) DESC, w.rowid DESC", mapper, 3, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectKeepWatchingWithAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            long userId_ = ((Number) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.userId))).longValue();
            $this$executeQuery.bindLong(0, Long.valueOf(userId_));
            $this$executeQuery.bindLong(1, Long.valueOf(userId_));
            $this$executeQuery.bindLong(2, Long.valueOf(userId_));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectKeepWatchingWithAnime";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectProgressByEpisodeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectProgressByEpisodeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectProgressByEpisodeQuery<T> extends Query<T> {
        private final int episode_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectProgressByEpisodeQuery(UserDataQueries this$0, int episode_id, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.episode_id = episode_id;
            this.user_id = user_id;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(1833376548, "SELECT WatchProgressEntity.episode_id, WatchProgressEntity.user_id, WatchProgressEntity.anime_id, WatchProgressEntity.episode_number, WatchProgressEntity.position_ms, WatchProgressEntity.duration_ms, WatchProgressEntity.updated_at, WatchProgressEntity.completed FROM WatchProgressEntity WHERE episode_id = ? AND user_id = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectProgressByEpisodeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf(this$1.episode_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectProgressByEpisode";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectProgressByAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectProgressByAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectProgressByAnimeQuery<T> extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectProgressByAnimeQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = anime_id;
            this.user_id = user_id;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1481174051, "SELECT WatchProgressEntity.episode_id, WatchProgressEntity.user_id, WatchProgressEntity.anime_id, WatchProgressEntity.episode_number, WatchProgressEntity.position_ms, WatchProgressEntity.duration_ms, WatchProgressEntity.updated_at, WatchProgressEntity.completed FROM WatchProgressEntity WHERE anime_id = ? AND user_id = ?\nORDER BY COALESCE(julianday(updated_at), 0) DESC, rowid DESC LIMIT 1", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectProgressByAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.anime_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectProgressByAnime";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$GetLatestProgressForSyncQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$GetLatestProgressForSyncQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "userId", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUserId", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class GetLatestProgressForSyncQuery<T> extends Query<T> {
        private final int userId;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetLatestProgressForSyncQuery(UserDataQueries this$0, int userId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.userId = userId;
        }

        private int getUserId() {
            return this.userId;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-1368355279, "WITH latest_time AS (\n    SELECT anime_id, MAX(COALESCE(julianday(updated_at), 0)) AS newest\n    FROM WatchProgressEntity\n    WHERE user_id = ?\n    GROUP BY anime_id\n),\nlatest_rows AS (\n    SELECT w.anime_id, MAX(w.rowid) AS row_id\n    FROM WatchProgressEntity w\n    INNER JOIN latest_time t ON t.anime_id = w.anime_id\n        AND COALESCE(julianday(w.updated_at), 0) = t.newest\n    WHERE w.user_id = ?\n    GROUP BY w.anime_id\n)\nSELECT w.episode_id, w.user_id, w.anime_id, w.episode_number, w.position_ms, w.duration_ms, w.updated_at, w.completed FROM WatchProgressEntity w\nWHERE w.user_id = ?\nAND w.rowid IN (SELECT row_id FROM latest_rows)\nORDER BY w.updated_at, w.episode_id", mapper, 3, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, GetLatestProgressForSyncQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            long userId_ = ((Number) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.userId))).longValue();
            $this$executeQuery.bindLong(0, Long.valueOf(userId_));
            $this$executeQuery.bindLong(1, Long.valueOf(userId_));
            $this$executeQuery.bindLong(2, Long.valueOf(userId_));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:getLatestProgressForSync";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$ShouldAutoCompleteAnimeQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0001\u0010\u00182\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00170\tH\u0016J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$ShouldAutoCompleteAnimeQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episodeId", "", "userId", "animeId", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IIILkotlin/jvm/functions/Function1;)V", "getEpisodeId", "()I", "getUserId", "getAnimeId", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class ShouldAutoCompleteAnimeQuery<T> extends Query<T> {
        private final int episodeId;
        private final int userId;
        private final int animeId;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShouldAutoCompleteAnimeQuery(UserDataQueries this$0, int episodeId, int userId, int animeId, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.episodeId = episodeId;
            this.userId = userId;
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

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"UserWatching", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"UserWatching", "AnimeEntity", "EpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(1294915234, "SELECT EXISTS(\n    SELECT 1\n    FROM UserWatching watching\n    INNER JOIN AnimeEntity anime ON anime.id = watching.anime_id\n    INNER JOIN EpisodeEntity episode\n        ON episode.id = ? AND episode.anime_id = watching.anime_id\n    WHERE watching.user_id = ?\n      AND watching.anime_id = ?\n      AND anime.status = 0\n      AND NOT EXISTS (\n          SELECT 1 FROM EpisodeEntity later\n          WHERE later.anime_id = episode.anime_id\n            AND later.number > episode.number\n      )\n)", mapper, 3, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, ShouldAutoCompleteAnimeQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.EpisodeEntityAdapter.getIdAdapter().encode(Integer.valueOf(this$1.episodeId)));
            $this$executeQuery.bindLong(1, (Long) this$0.UserWatchingAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.userId)));
            $this$executeQuery.bindLong(2, (Long) this$0.UserWatchingAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.animeId)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:shouldAutoCompleteAnime";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxProgressUpdatedAtQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$MaxProgressUpdatedAtQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class MaxProgressUpdatedAtQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaxProgressUpdatedAtQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-891755660, "SELECT MAX(updated_at) FROM WatchProgressEntity WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, MaxProgressUpdatedAtQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:maxProgressUpdatedAt";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$IsEpisodeViewedQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$IsEpisodeViewedQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "episode_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getEpisode_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class IsEpisodeViewedQuery<T> extends Query<T> {
        private final int episode_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsEpisodeViewedQuery(UserDataQueries this$0, int episode_id, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.episode_id = episode_id;
            this.user_id = user_id;
        }

        private int getEpisode_id() {
            return this.episode_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"ViewedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"ViewedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(1361891998, "SELECT EXISTS(SELECT 1 FROM ViewedEpisodeEntity WHERE episode_id = ? AND user_id = ?)", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, IsEpisodeViewedQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.ViewedEpisodeEntityAdapter.getEpisode_idAdapter().encode(Integer.valueOf(this$1.episode_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:isEpisodeViewed";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewedEpisodeIdsQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0001\u0010\u00162\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00150\bH\u0016J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectViewedEpisodeIdsQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "anime_id", "", "user_id", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;IILkotlin/jvm/functions/Function1;)V", "getAnime_id", "()I", "getUser_id", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectViewedEpisodeIdsQuery<T> extends Query<T> {
        private final int anime_id;
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectViewedEpisodeIdsQuery(UserDataQueries this$0, int anime_id, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.anime_id = anime_id;
            this.user_id = user_id;
        }

        private int getAnime_id() {
            return this.anime_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"ViewedEpisodeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"ViewedEpisodeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-833304300, "SELECT episode_id FROM ViewedEpisodeEntity WHERE anime_id = ? AND user_id = ?", mapper, 2, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, SelectViewedEpisodeIdsQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.ViewedEpisodeEntityAdapter.getAnime_idAdapter().encode(Integer.valueOf(this$1.anime_id)));
            $this$executeQuery.bindLong(1, (Long) this$0.ViewedEpisodeEntityAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectViewedEpisodeIds";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectSearchedAnimesQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$SelectSearchedAnimesQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "value", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;JLkotlin/jvm/functions/Function1;)V", "getValue", "()J", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class SelectSearchedAnimesQuery<T> extends Query<T> {
        private final long value;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectSearchedAnimesQuery(UserDataQueries this$0, long value, Function1<? super SqlCursor, ? extends T> function1) {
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
            this.this$0.getDriver().addListener(new String[]{"SearchedAnimeEntity", "AnimeEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"SearchedAnimeEntity", "AnimeEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.this$0.getDriver().executeQuery(-111192167, "SELECT s.anime_id, s.visited_at, a.name, a.poster FROM SearchedAnimeEntity s\nINNER JOIN AnimeEntity a ON a.id = s.anime_id\nORDER BY s.visited_at DESC\nLIMIT ?", mapper, 1, (v1) -> {
                return execute$lambda$0(r5, v1);
            });
        }

        private static final Unit execute$lambda$0(SelectSearchedAnimesQuery this$0, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, Long.valueOf(this$0.value));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:selectSearchedAnimes";
        }
    }

    /* JADX INFO: compiled from: UserDataQueries.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserDataQueries$GetAllProgressQuery.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0007H\u0016J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries$GetAllProgressQuery;", "T", "", "Lapp/cash/sqldelight/Query;", "user_id", "", "mapper", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/UserDataQueries;ILkotlin/jvm/functions/Function1;)V", "getUser_id", "()I", "addListener", "", "listener", "Lapp/cash/sqldelight/Query$Listener;", "removeListener", "execute", "Lapp/cash/sqldelight/db/QueryResult;", "R", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private final class GetAllProgressQuery<T> extends Query<T> {
        private final int user_id;
        private /* synthetic */ UserDataQueries this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetAllProgressQuery(UserDataQueries this$0, int user_id, Function1<? super SqlCursor, ? extends T> function1) {
            super(function1);
            Intrinsics.checkNotNullParameter(function1, "mapper");
            this.this$0 = this$0;
            this.user_id = user_id;
        }

        private int getUser_id() {
            return this.user_id;
        }

        public final void addListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().addListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final void removeListener(Query.Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.this$0.getDriver().removeListener(new String[]{"WatchProgressEntity"}, listener);
        }

        public final <R> QueryResult<R> execute(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            SqlDriver driver = this.this$0.getDriver();
            UserDataQueries userDataQueries = this.this$0;
            return driver.executeQuery(-884879153, "SELECT WatchProgressEntity.episode_id, WatchProgressEntity.user_id, WatchProgressEntity.anime_id, WatchProgressEntity.episode_number, WatchProgressEntity.position_ms, WatchProgressEntity.duration_ms, WatchProgressEntity.updated_at, WatchProgressEntity.completed FROM WatchProgressEntity WHERE user_id = ?", mapper, 1, (v2) -> {
                return execute$lambda$0(r5, r6, v2);
            });
        }

        private static final Unit execute$lambda$0(UserDataQueries this$0, GetAllProgressQuery this$1, SqlPreparedStatement $this$executeQuery) {
            Intrinsics.checkNotNullParameter($this$executeQuery, "$this$executeQuery");
            $this$executeQuery.bindLong(0, (Long) this$0.WatchProgressEntityAdapter.getUser_idAdapter().encode(Integer.valueOf(this$1.user_id)));
            return Unit.INSTANCE;
        }

        public final String toString() {
            return "UserData.sq:getAllProgress";
        }
    }

    public final Query<SelectFavoritesForSync> selectFavoritesForSync(int user_id) {
        C03472 c03472 = C03472.INSTANCE;
        Intrinsics.checkNotNullParameter(c03472, "mapper");
        return new SelectFavoritesForSyncQuery(this, user_id, (v2) -> {
            return selectFavoritesForSync$lambda$0(r4, r5, v2);
        });
    }

    private Query<MaxFavoriteUpdatedAt> maxFavoriteUpdatedAt(int user_id) {
        C03422 c03422 = C03422.INSTANCE;
        Intrinsics.checkNotNullParameter(c03422, "mapper");
        return new MaxFavoriteUpdatedAtQuery(this, user_id, (v1) -> {
            return maxFavoriteUpdatedAt$lambda$0(r4, v1);
        });
    }

    public final Query<SelectWatchingForSync> selectWatchingForSync(int user_id) {
        C03572 c03572 = C03572.INSTANCE;
        Intrinsics.checkNotNullParameter(c03572, "mapper");
        return new SelectWatchingForSyncQuery(this, user_id, (v2) -> {
            return selectWatchingForSync$lambda$0(r4, r5, v2);
        });
    }

    private Query<MaxWatchingUpdatedAt> maxWatchingUpdatedAt(int user_id) {
        C03462 c03462 = C03462.INSTANCE;
        Intrinsics.checkNotNullParameter(c03462, "mapper");
        return new MaxWatchingUpdatedAtQuery(this, user_id, (v1) -> {
            return maxWatchingUpdatedAt$lambda$0(r4, v1);
        });
    }

    public final Query<SelectViewsForSync> selectViewsForSync(int user_id) {
        C03532 c03532 = C03532.INSTANCE;
        Intrinsics.checkNotNullParameter(c03532, "mapper");
        return new SelectViewsForSyncQuery(this, user_id, (v2) -> {
            return selectViewsForSync$lambda$0(r4, r5, v2);
        });
    }

    private Query<MaxViewUpdatedAt> maxViewUpdatedAt(int user_id) {
        C03442 c03442 = C03442.INSTANCE;
        Intrinsics.checkNotNullParameter(c03442, "mapper");
        return new MaxViewUpdatedAtQuery(this, user_id, (v1) -> {
            return maxViewUpdatedAt$lambda$0(r4, v1);
        });
    }

    public final Query<SelectWatchLaterForSync> selectWatchLaterForSync(int user_id) {
        C03552 c03552 = C03552.INSTANCE;
        Intrinsics.checkNotNullParameter(c03552, "mapper");
        return new SelectWatchLaterForSyncQuery(this, user_id, (v2) -> {
            return selectWatchLaterForSync$lambda$0(r4, r5, v2);
        });
    }

    private Query<MaxWatchLaterUpdatedAt> maxWatchLaterUpdatedAt(int user_id) {
        C03452 c03452 = C03452.INSTANCE;
        Intrinsics.checkNotNullParameter(c03452, "mapper");
        return new MaxWatchLaterUpdatedAtQuery(this, user_id, (v1) -> {
            return maxWatchLaterUpdatedAt$lambda$0(r4, v1);
        });
    }

    public final Query<SelectFavoritesWithAnime> selectFavoritesWithAnime(int user_id) {
        C03482 c03482 = C03482.INSTANCE;
        Intrinsics.checkNotNullParameter(c03482, "mapper");
        return new SelectFavoritesWithAnimeQuery(this, user_id, (v2) -> {
            return selectFavoritesWithAnime$lambda$0(r4, r5, v2);
        });
    }

    public final Query<SelectWatchingWithAnime> selectWatchingWithAnime(int user_id) {
        C03582 c03582 = C03582.INSTANCE;
        Intrinsics.checkNotNullParameter(c03582, "mapper");
        return new SelectWatchingWithAnimeQuery(this, user_id, (v2) -> {
            return selectWatchingWithAnime$lambda$0(r4, r5, v2);
        });
    }

    public final Query<SelectViewsWithAnime> selectViewsWithAnime(int user_id) {
        C03542 c03542 = C03542.INSTANCE;
        Intrinsics.checkNotNullParameter(c03542, "mapper");
        return new SelectViewsWithAnimeQuery(this, user_id, (v2) -> {
            return selectViewsWithAnime$lambda$0(r4, r5, v2);
        });
    }

    public final Query<SelectWatchLaterWithAnime> selectWatchLaterWithAnime(int user_id) {
        C03562 c03562 = C03562.INSTANCE;
        Intrinsics.checkNotNullParameter(c03562, "mapper");
        return new SelectWatchLaterWithAnimeQuery(this, user_id, (v2) -> {
            return selectWatchLaterWithAnime$lambda$0(r4, r5, v2);
        });
    }

    public final Query<SelectKeepWatchingWithAnime> selectKeepWatchingWithAnime(int userId) {
        C03492 c03492 = C03492.INSTANCE;
        Intrinsics.checkNotNullParameter(c03492, "mapper");
        return new SelectKeepWatchingWithAnimeQuery(this, userId, (v2) -> {
            return selectKeepWatchingWithAnime$lambda$0(r4, r5, v2);
        });
    }

    public final Query<WatchProgressEntity> selectProgressByEpisode(int episode_id, int user_id) {
        C03512 c03512 = C03512.INSTANCE;
        Intrinsics.checkNotNullParameter(c03512, "mapper");
        return new SelectProgressByEpisodeQuery(this, episode_id, user_id, (v2) -> {
            return selectProgressByEpisode$lambda$0(r5, r6, v2);
        });
    }

    public final Query<WatchProgressEntity> selectProgressByAnime(int anime_id, int user_id) {
        C03502 c03502 = C03502.INSTANCE;
        Intrinsics.checkNotNullParameter(c03502, "mapper");
        return new SelectProgressByAnimeQuery(this, anime_id, user_id, (v2) -> {
            return selectProgressByAnime$lambda$0(r5, r6, v2);
        });
    }

    public final Query<WatchProgressEntity> getLatestProgressForSync(int userId) {
        C03412 c03412 = C03412.INSTANCE;
        Intrinsics.checkNotNullParameter(c03412, "mapper");
        return new GetLatestProgressForSyncQuery(this, userId, (v2) -> {
            return getLatestProgressForSync$lambda$0(r4, r5, v2);
        });
    }

    private Query<MaxProgressUpdatedAt> maxProgressUpdatedAt(int user_id) {
        C03432 c03432 = C03432.INSTANCE;
        Intrinsics.checkNotNullParameter(c03432, "mapper");
        return new MaxProgressUpdatedAtQuery(this, user_id, (v1) -> {
            return maxProgressUpdatedAt$lambda$0(r4, v1);
        });
    }

    public final Query<SelectSearchedAnimes> selectSearchedAnimes(long value_) {
        C03522 c03522 = C03522.INSTANCE;
        Intrinsics.checkNotNullParameter(c03522, "mapper");
        return new SelectSearchedAnimesQuery(this, value_, (v2) -> {
            return selectSearchedAnimes$lambda$0(r4, r5, v2);
        });
    }

    private Query<WatchProgressEntity> getAllProgress(int user_id) {
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        Intrinsics.checkNotNullParameter(anonymousClass2, "mapper");
        return new GetAllProgressQuery(this, user_id, (v2) -> {
            return getAllProgress$lambda$0(r4, r5, v2);
        });
    }
}
