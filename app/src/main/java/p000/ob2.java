package p000;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteProgram;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes.dex */
public final class ob2 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f8923i = 0;

    /* JADX INFO: renamed from: a */
    public final mb2 f8924a;

    /* JADX INFO: renamed from: b */
    public final C0777qv f8925b;

    /* JADX INFO: renamed from: c */
    public final ub2 f8926c;

    /* JADX INFO: renamed from: d */
    public final if2 f8927d;

    /* JADX INFO: renamed from: e */
    public final jb2 f8928e;

    /* JADX INFO: renamed from: f */
    public final lb2 f8929f;

    /* JADX INFO: renamed from: g */
    public SQLiteDatabase f8930g;

    /* JADX INFO: renamed from: h */
    public boolean f8931h;

    public ob2(Context context, String str, w30 w30Var, C0777qv c0777qv, sg1 sg1Var) {
        try {
            mb2 mb2Var = new mb2(context, c0777qv, "firestore." + URLEncoder.encode(str, "utf-8") + "." + URLEncoder.encode(w30Var.f13703a, "utf-8") + "." + URLEncoder.encode(w30Var.f13704b, "utf-8"));
            this.f8929f = new lb2(this);
            this.f8924a = mb2Var;
            this.f8925b = c0777qv;
            this.f8926c = new ub2(this, c0777qv);
            this.f8927d = new if2(this, c0777qv);
            this.f8928e = new jb2(this, sg1Var);
        } catch (UnsupportedEncodingException e) {
            C0933v1.m7857d(e);
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5834a(SQLiteProgram sQLiteProgram, Object[] objArr) {
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                sQLiteProgram.bindNull(i + 1);
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i + 1, (String) obj);
            } else if (obj instanceof Integer) {
                sQLiteProgram.bindLong(i + 1, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                sQLiteProgram.bindLong(i + 1, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                sQLiteProgram.bindDouble(i + 1, ((Double) obj).doubleValue());
            } else {
                if (!(obj instanceof byte[])) {
                    iw2.m4262l("Unknown argument %s of type %s", obj, obj.getClass());
                    throw null;
                }
                sQLiteProgram.bindBlob(i + 1, (byte[]) obj);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5835b(String str, Object... objArr) {
        this.f8930g.execSQL(str, objArr);
    }

    /* JADX INFO: renamed from: c */
    public final s31 m5836c(vv2 vv2Var) {
        return new s31(this, this.f8925b, vv2Var);
    }

    /* JADX INFO: renamed from: d */
    public final hb2 m5837d(vv2 vv2Var) {
        return new hb2(this, this.f8925b, vv2Var);
    }

    /* JADX INFO: renamed from: e */
    public final C0482j4 m5838e(vv2 vv2Var, hb2 hb2Var) {
        return new C0482j4(this, this.f8925b, vv2Var, hb2Var);
    }

    /* JADX INFO: renamed from: f */
    public final jb2 m5839f() {
        return this.f8928e;
    }

    /* JADX INFO: renamed from: g */
    public final s31 m5840g(String str) {
        return new s31(19, this.f8930g, str);
    }

    /* JADX INFO: renamed from: h */
    public final Object m5841h(String str, um2 um2Var) {
        xx0.m8677e(1, "ob2", "Starting transaction: %s", str);
        this.f8930g.beginTransactionWithListener(this.f8929f);
        try {
            Object obj = um2Var.get();
            this.f8930g.setTransactionSuccessful();
            return obj;
        } finally {
            this.f8930g.endTransaction();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5842i(Runnable runnable, String str) {
        xx0.m8677e(1, "ob2", "Starting transaction: %s", str);
        this.f8930g.beginTransactionWithListener(this.f8929f);
        try {
            runnable.run();
            this.f8930g.setTransactionSuccessful();
        } finally {
            this.f8930g.endTransaction();
        }
    }
}
