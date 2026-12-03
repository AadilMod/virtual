package p000;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.internal.CheckableImageButton;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ij1 implements ln2, c60, OnSuccessListener, Continuation, InterfaceC0500jm, InterfaceC0770qo, eu1, ho2, OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5620a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5621b;

    public /* synthetic */ ij1(Object obj, int i) {
        this.f5620a = i;
        this.f5621b = obj;
    }

    @Override // p000.c60
    /* JADX INFO: renamed from: a */
    public void mo918a(d12 d12Var) {
        ((j12) this.f5621b).f5934a = d12Var.get();
    }

    @Override // p000.ln2
    /* JADX INFO: renamed from: b */
    public void mo4112b() {
        ((mo1) this.f5621b).m5389X(true);
    }

    @Override // p000.ho2
    /* JADX INFO: renamed from: c */
    public Object mo919c() {
        int i = this.f5620a;
        Object obj = this.f5621b;
        switch (i) {
            case 15:
                fb2 fb2Var = (fb2) ((C0640ne) obj).f8404i;
                SQLiteDatabase sQLiteDatabaseM3026f = fb2Var.m3026f();
                sQLiteDatabaseM3026f.beginTransaction();
                try {
                    sQLiteDatabaseM3026f.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseM3026f.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + fb2Var.f3864b.m7995k()).execute();
                    sQLiteDatabaseM3026f.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseM3026f.endTransaction();
                }
            default:
                if2 if2Var = (if2) obj;
                SQLiteDatabase sQLiteDatabaseM3026f2 = ((fb2) if2Var.f5507c).m3026f();
                sQLiteDatabaseM3026f2.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseM3026f2.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            o51 o51VarM1383a = C0104cf.m1383a();
                            o51VarM1383a.m5782N(cursorRawQuery.getString(1));
                            o51VarM1383a.f8861d = rz1.m7152b(cursorRawQuery.getInt(2));
                            String string = cursorRawQuery.getString(3);
                            o51VarM1383a.f8860c = string == null ? null : Base64.decode(string, 0);
                            arrayList.add(o51VarM1383a.m5793o());
                            break;
                        }
                        cursorRawQuery.close();
                        sQLiteDatabaseM3026f2.setTransactionSuccessful();
                        sQLiteDatabaseM3026f2.endTransaction();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            ((s31) if2Var.f5508d).m7192T((C0104cf) obj2, 1, false);
                        }
                        return null;
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseM3026f2.endTransaction();
                    throw th2;
                }
        }
    }

    @Override // p000.InterfaceC0770qo
    /* JADX INFO: renamed from: d */
    public void mo4113d() {
        nj2 nj2Var = (nj2) this.f5621b;
        CheckableImageButton checkableImageButton = nj2Var.f8501d;
        iw2.m4238J(checkableImageButton, nj2Var.f8506o, checkableImageButton.getContentDescription());
    }

    /* JADX INFO: renamed from: e */
    public void m4114e(byte[] bArr) {
        ((ry0) this.f5621b).m7147f(new C0982wd(bArr, null));
    }

    @Override // p000.InterfaceC0500jm
    public void onCancel() {
        ((ui2) this.f5621b).m7726a();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i = this.f5620a;
        Object obj = this.f5621b;
        switch (i) {
            case 16:
                task.getClass();
                ((C0613mo) obj).invoke(Boolean.TRUE);
                break;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                gf2.m3357f((Intent) obj);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i = this.f5620a;
        Object obj2 = this.f5621b;
        switch (i) {
            case 4:
                ((v12) obj2).invoke(obj);
                break;
            case 5:
                ((C0782r) obj2).invoke(obj);
                break;
            case 6:
                ((C0613mo) obj2).invoke(obj);
                break;
            default:
                ((v12) obj2).invoke(obj);
                break;
        }
    }

    @Override // p000.eu1
    /* JADX INFO: renamed from: r */
    public y23 mo2816r(View view, y23 y23Var) {
        lo2 lo2Var = (lo2) this.f5621b;
        ArrayList arrayList = lo2Var.f7375b;
        v23 v23Var = y23Var.f14701a;
        a61 a61VarM95b = a61.m95b(v23Var.mo5527h(519), v23Var.mo5527h(64));
        a61 a61VarM95b2 = a61.m95b(v23Var.mo5528i(519), v23Var.mo5528i(64));
        if (!a61VarM95b.equals(lo2Var.f7376c) || !a61VarM95b2.equals(lo2Var.f7377d)) {
            lo2Var.f7376c = a61VarM95b;
            lo2Var.f7377d = a61VarM95b2;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                j02 j02Var = (j02) arrayList.get(size);
                j02Var.f5926c = a61VarM95b;
                j02Var.f5927d = a61VarM95b2;
                j02Var.m4329c();
            }
        }
        return y23Var;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        j22 j22Var = (j22) this.f5621b;
        i22 i22Var = j22Var.f5950a;
        FirebaseFirestore firebaseFirestore = j22Var.f5951b;
        return new s22(new j22(i22Var, firebaseFirestore), (g03) task.getResult(), firebaseFirestore);
    }
}
