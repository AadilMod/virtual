package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kv2 implements ho2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6979a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fb2 f6980b;

    public /* synthetic */ kv2(fb2 fb2Var, int i) {
        this.f6979a = i;
        this.f6980b = fb2Var;
    }

    @Override // p000.ho2
    /* JADX INFO: renamed from: c */
    public final Object mo919c() {
        int i = this.f6979a;
        fb2 fb2Var = this.f6980b;
        switch (i) {
            case 0:
                fb2Var.getClass();
                int i2 = C0322er.f3624e;
                if2 if2Var = new if2(8);
                if2Var.f5507c = null;
                if2Var.f5508d = new ArrayList();
                if2Var.f5509e = null;
                if2Var.f5506b = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseM3026f = fb2Var.m3026f();
                sQLiteDatabaseM3026f.beginTransaction();
                try {
                    C0322er c0322er = (C0322er) fb2.m3024B(sQLiteDatabaseM3026f.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new v00(fb2Var, map, if2Var, 10));
                    sQLiteDatabaseM3026f.setTransactionSuccessful();
                    return c0322er;
                } finally {
                    sQLiteDatabaseM3026f.endTransaction();
                }
            default:
                long jM7995k = fb2Var.f3864b.m7995k() - fb2Var.f3866d.f15399d;
                SQLiteDatabase sQLiteDatabaseM3026f2 = fb2Var.m3026f();
                sQLiteDatabaseM3026f2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jM7995k)};
                    Cursor cursorRawQuery = sQLiteDatabaseM3026f2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            fb2Var.m3029y(cursorRawQuery.getInt(0), nf1.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseM3026f2.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseM3026f2.setTransactionSuccessful();
                    sQLiteDatabaseM3026f2.endTransaction();
                    return Integer.valueOf(iDelete);
                } catch (Throwable th2) {
                    sQLiteDatabaseM3026f2.endTransaction();
                    throw th2;
                }
        }
    }
}
