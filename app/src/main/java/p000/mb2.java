package p000;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
public final class mb2 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public final C0777qv f7707a;

    /* JADX INFO: renamed from: b */
    public boolean f7708b;

    public mb2(Context context, C0777qv c0777qv, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 18);
        this.f7707a = c0777qv;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f7708b = true;
        sQLiteDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", new String[0]).close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.f7708b) {
            onConfigure(sQLiteDatabase);
        }
        new ev1(16, sQLiteDatabase, this.f7707a).m2828L(0);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (this.f7708b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.f7708b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (!this.f7708b) {
            onConfigure(sQLiteDatabase);
        }
        new ev1(16, sQLiteDatabase, this.f7707a).m2828L(i);
    }
}
