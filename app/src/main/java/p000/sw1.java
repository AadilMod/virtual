package p000;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.tasks.OnFailureListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sw1 implements OnFailureListener, db2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f12133a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12134b;

    public /* synthetic */ sw1(long j, C0104cf c0104cf) {
        this.f12133a = j;
        this.f12134b = c0104cf;
    }

    @Override // p000.db2
    public Object apply(Object obj) {
        C0104cf c0104cf = (C0104cf) this.f12134b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f12133a));
        String str = c0104cf.f1676a;
        nz1 nz1Var = c0104cf.f1678c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(rz1.m7151a(nz1Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(rz1.m7151a(nz1Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        fx1 fx1Var = (fx1) this.f12134b;
        s31 s31Var = fx1Var.f4282y;
        if (this.f12133a != fx1Var.f4253B) {
            s31Var.m7205p("Ignoring getToken error, because this was not the latest attempt.", null, new Object[0]);
            return;
        }
        fx1Var.f4265h = ax1.f1031a;
        s31Var.m7205p("Error fetching token: " + exc, null, new Object[0]);
        fx1Var.m3189o();
    }

    public /* synthetic */ sw1(fx1 fx1Var, long j) {
        this.f12134b = fx1Var;
        this.f12133a = j;
    }
}
