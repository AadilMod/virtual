package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: j9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0487j9 implements OnCompleteListener, db2, ho2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f6074a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6075b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6076c;

    public /* synthetic */ C0487j9(vt0 vt0Var, long j, y30 y30Var) {
        this.f6075b = vt0Var;
        this.f6074a = j;
        this.f6076c = y30Var;
    }

    @Override // p000.db2
    public Object apply(Object obj) {
        String str = (String) this.f6075b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i = ((nf1) this.f6076c).f8442a;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.f6074a;
            if (z) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // p000.ho2
    /* JADX INFO: renamed from: c */
    public Object mo919c() {
        C0640ne c0640ne = (C0640ne) this.f6075b;
        C0104cf c0104cf = (C0104cf) this.f6076c;
        fb2 fb2Var = (fb2) c0640ne.f8399d;
        long jM7995k = ((vh1) c0640ne.f8402g).m7995k() + this.f6074a;
        fb2Var.getClass();
        fb2Var.m3027w(new sw1(jM7995k, c0104cf));
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        C0598m9.m5274f((vt0) this.f6075b, this.f6074a, (y30) this.f6076c, task);
    }

    public /* synthetic */ C0487j9(Object obj, long j, Object obj2) {
        this.f6075b = obj;
        this.f6076c = obj2;
        this.f6074a = j;
    }
}
