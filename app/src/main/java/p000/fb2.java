package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fb2 implements Closeable {

    /* JADX INFO: renamed from: f */
    public static final uf0 f3862f = new uf0("proto");

    /* JADX INFO: renamed from: a */
    public final qd2 f3863a;

    /* JADX INFO: renamed from: b */
    public final vh1 f3864b;

    /* JADX INFO: renamed from: c */
    public final vh1 f3865c;

    /* JADX INFO: renamed from: d */
    public final C1093zd f3866d;

    /* JADX INFO: renamed from: e */
    public final e12 f3867e;

    public fb2(vh1 vh1Var, vh1 vh1Var2, C1093zd c1093zd, qd2 qd2Var, e12 e12Var) {
        this.f3863a = qd2Var;
        this.f3864b = vh1Var;
        this.f3865c = vh1Var2;
        this.f3866d = c1093zd;
        this.f3867e = e12Var;
    }

    /* JADX INFO: renamed from: A */
    public static String m3023A(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((C0872te) it.next()).f12355a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: B */
    public static Object m3024B(Cursor cursor, db2 db2Var) {
        try {
            return db2Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: g */
    public static Long m3025g(SQLiteDatabase sQLiteDatabase, C0104cf c0104cf) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c0104cf.f1676a, String.valueOf(rz1.m7151a(c0104cf.f1678c))));
        byte[] bArr = c0104cf.f1677b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3863a.close();
    }

    /* JADX INFO: renamed from: f */
    public final SQLiteDatabase m3026f() {
        qd2 qd2Var = this.f3863a;
        Objects.requireNonNull(qd2Var);
        vh1 vh1Var = this.f3865c;
        long jM7995k = vh1Var.m7995k();
        while (true) {
            try {
                return qd2Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (vh1Var.m7995k() >= ((long) this.f3866d.f15398c) + jM7995k) {
                    throw new go2("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final Object m3027w(db2 db2Var) {
        SQLiteDatabase sQLiteDatabaseM3026f = m3026f();
        sQLiteDatabaseM3026f.beginTransaction();
        try {
            Object objApply = db2Var.apply(sQLiteDatabaseM3026f);
            sQLiteDatabaseM3026f.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM3026f.endTransaction();
        }
    }

    /* JADX INFO: renamed from: x */
    public final ArrayList m3028x(SQLiteDatabase sQLiteDatabase, C0104cf c0104cf, int i) {
        ArrayList arrayList = new ArrayList();
        Long lM3025g = m3025g(sQLiteDatabase, c0104cf);
        if (lM3025g == null) {
            return arrayList;
        }
        m3024B(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob", "experiment_ids_encrypted_list_blob", "pseudonymous_id_update_receiver_class_name"}, "context_id = ?", new String[]{lM3025g.toString()}, null, null, null, String.valueOf(i)), new v00(this, arrayList, c0104cf, 8));
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    public final void m3029y(long j, nf1 nf1Var, String str) {
        m3027w(new C0487j9(str, j, nf1Var));
    }

    /* JADX INFO: renamed from: z */
    public final Object m3030z(ho2 ho2Var) {
        SQLiteDatabase sQLiteDatabaseM3026f = m3026f();
        vh1 vh1Var = this.f3865c;
        long jM7995k = vh1Var.m7995k();
        while (true) {
            try {
                sQLiteDatabaseM3026f.beginTransaction();
                try {
                    Object objMo919c = ho2Var.mo919c();
                    sQLiteDatabaseM3026f.setTransactionSuccessful();
                    return objMo919c;
                } finally {
                    sQLiteDatabaseM3026f.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (vh1Var.m7995k() >= ((long) this.f3866d.f15398c) + jM7995k) {
                    throw new go2("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
