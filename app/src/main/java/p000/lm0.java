package p000;

import android.database.Cursor;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lm0 implements Continuation, um2, InterfaceC0822s2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7341a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7342b;

    public /* synthetic */ lm0(Object obj, int i) {
        this.f7342b = obj;
        this.f7341a = i;
    }

    @Override // p000.InterfaceC0822s2
    /* JADX INFO: renamed from: f */
    public boolean mo819f(View view) {
        ((SideSheetBehavior) this.f7342b).m1607v(this.f7341a);
        return true;
    }

    @Override // p000.um2
    public Object get() {
        op1 op1VarM4347e;
        C1019xd c1019xd = (C1019xd) this.f7342b;
        C0482j4 c0482j4 = (C0482j4) c1019xd.f14351d;
        s31 s31VarM5840g = ((ob2) c0482j4.f5988b).m5840g("SELECT SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id = ?");
        String str = (String) c0482j4.f5991e;
        int i = this.f7341a;
        s31VarM5840g.m7203m(1000000, str, Integer.valueOf(i));
        Cursor cursorM7194V = s31VarM5840g.m7194V();
        try {
            if (cursorM7194V.moveToFirst()) {
                op1VarM4347e = c0482j4.m4347e(cursorM7194V.getBlob(0), i);
                cursorM7194V.close();
            } else {
                cursorM7194V.close();
                op1VarM4347e = null;
            }
            iw2.m4271v(op1VarM4347e != null, "Attempt to reject nonexistent batch!", new Object[0]);
            ((C0482j4) c1019xd.f14351d).m4364v(op1VarM4347e);
            ((C0482j4) c1019xd.f14351d).m4359q();
            ((s31) c1019xd.f14352e).m7190R(i);
            if2 if2Var = (if2) c1019xd.f14354g;
            if2Var.m4060f0(((if2) if2Var.f5506b).m4032E(op1VarM4347e.m6285b()));
            return ((if2) c1019xd.f14354g).m4035H(op1VarM4347e.m6285b());
        } catch (Throwable th) {
            if (cursorM7194V != null) {
                try {
                    cursorM7194V.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        mm0 mm0Var = (mm0) this.f7342b;
        int i = this.f7341a;
        synchronized (mm0Var) {
            try {
                if (i != mm0Var.f7919l) {
                    xx0.m8677e(1, "FirebaseAuthCredentialsProvider", "getToken aborted due to token change", new Object[0]);
                    return mm0Var.m5382S();
                }
                if (task.isSuccessful()) {
                    return Tasks.forResult(((ix0) task.getResult()).f5861a);
                }
                return Tasks.forException(task.getException());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
