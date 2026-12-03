package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tb2 implements InterfaceC1075yw {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ev1 f12324b;

    public /* synthetic */ tb2(ev1 ev1Var, int i) {
        this.f12323a = i;
        this.f12324b = ev1Var;
    }

    @Override // p000.InterfaceC1075yw
    public final void accept(Object obj) {
        int i = this.f12323a;
        ev1 ev1Var = this.f12324b;
        Cursor cursor = (Cursor) obj;
        switch (i) {
            case 0:
                int i2 = cursor.getInt(0);
                try {
                    so2 so2Var = (so2) bp2.m1131M(cursor.getBlob(1)).m4891s();
                    so2Var.m3527d();
                    bp2.m1137y((bp2) so2Var.f4710b);
                    ((SQLiteDatabase) ev1Var.f3682b).execSQL("UPDATE targets SET target_proto = ? WHERE target_id = ?", new Object[]{((bp2) so2Var.m3525b()).m6880d(), Integer.valueOf(i2)});
                    return;
                } catch (f81 unused) {
                    iw2.m4262l("Failed to decode Query data for target %s", Integer.valueOf(i2));
                    throw null;
                }
            default:
                String string = cursor.getString(0);
                long j = cursor.getLong(1);
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) ev1Var.f3682b;
                Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(new nb2(new Object[]{string, Long.valueOf(j)}), "SELECT batch_id FROM mutations WHERE uid = ? AND batch_id <= ?", null, null);
                while (cursorRawQueryWithFactory.moveToNext()) {
                    try {
                        int i3 = cursorRawQueryWithFactory.getInt(0);
                        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
                        sQLiteStatementCompileStatement.bindString(1, string);
                        sQLiteStatementCompileStatement.bindLong(2, i3);
                        iw2.m4271v(sQLiteStatementCompileStatement.executeUpdateDelete() != 0, "Mutation batch (%s, %d) did not exist", string, Integer.valueOf(i3));
                        sQLiteDatabase.execSQL("DELETE FROM document_mutations WHERE uid = ? AND batch_id = ?", new Object[]{string, Integer.valueOf(i3)});
                    } catch (Throwable th) {
                        if (cursorRawQueryWithFactory != null) {
                            try {
                                cursorRawQueryWithFactory.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            break;
                        }
                        throw th;
                    }
                }
                cursorRawQueryWithFactory.close();
                return;
        }
    }
}
