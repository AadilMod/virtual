package p000;

import android.content.Context;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r00 implements OnFailureListener, ku0, OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11304a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11305b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11306c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f11307d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f11308e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f11309f;

    public /* synthetic */ r00(vw0 vw0Var, rw0 rw0Var, b00 b00Var, Executor executor, CancellationSignal cancellationSignal) {
        this.f11304a = 1;
        this.f11308e = vw0Var;
        this.f11309f = rw0Var;
        this.f11305b = b00Var;
        this.f11306c = executor;
        this.f11307d = cancellationSignal;
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        s41 s41Var = (s41) this.f11308e;
        String str = (String) this.f11309f;
        o41 o41Var = (o41) this.f11307d;
        q41 q41Var = (q41) this.f11306c;
        p41 p41Var = (p41) this.f11305b;
        s41Var.getClass();
        x61 x61VarM8869w = ((yj0) obj).m8869w();
        int i = fp0.f4086a;
        xk1.m8604v(x61VarM8869w, "source is null");
        bq0 bq0Var = new bq0(new bq0(new bq0(new bq0(new qp0(x61VarM8869w, 2), new o41(s41Var, 2), 0), new sn0(str, 4), 0).m3118b(o41Var).m3118b(q41Var).m3118b(p41Var)), new w73(new ib0(5)), 1);
        int i2 = fp0.f4086a;
        xk1.m8572G(i2, "bufferSize");
        return new ik1(new xp0(new fq0(bq0Var, i2)), new q41(s41Var, str, 0), 0);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        List listM2335f;
        RunnableC0707p runnableC0707p = (RunnableC0707p) this.f11308e;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f11309f;
        t20 t20Var = (t20) this.f11307d;
        y30 y30Var = (y30) this.f11306c;
        l72 l72Var = (l72) this.f11305b;
        l72 l72Var2 = (l72) runnableC0707p.f10042e;
        if (taskCompletionSource.getTask().isComplete()) {
            return;
        }
        if (!task.isSuccessful()) {
            if (!t20Var.f12207a.f5391a.isEmpty()) {
                taskCompletionSource.setResult(t20Var);
                return;
            }
            Exception exception = task.getException();
            Objects.requireNonNull(exception);
            taskCompletionSource.setException(exception);
            return;
        }
        rr1 rr1VarM4667a = k61.m4667a(task.getResult(), jf0.f6169e);
        t22 t22VarM8725d = y30Var.m8725d();
        iw1 iw1Var = t22VarM8725d.f12212a;
        l72Var2.m4992h(t22VarM8725d, true);
        boolean zM6395d = t22VarM8725d.f12213b.m6395d();
        do2 do2Var = l72Var2.f7110n;
        if (zM6395d) {
            listM2335f = do2Var.m2335f(iw1Var, rr1VarM4667a);
        } else {
            listM2335f = (List) do2Var.f3098g.m8922a(new tn2(do2Var, do2Var.m2338k(t22VarM8725d), iw1Var, rr1VarM4667a, 1));
        }
        l72Var.m4993i(listM2335f);
        taskCompletionSource.setResult(new t20(new y30(y30Var.f14708a, y30Var.f14709b), new i51(rr1VarM4667a, y30Var.m8725d().f12213b.f10097e)));
        l72Var2.m4992h(t22VarM8725d, false);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        int i = this.f11304a;
        Object obj = this.f11307d;
        Object obj2 = this.f11306c;
        Object obj3 = this.f11305b;
        Object obj4 = this.f11309f;
        Object obj5 = this.f11308e;
        switch (i) {
            case 0:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$6((CredentialProviderPlayServicesImpl) obj5, (C0079bq) obj4, (CancellationSignal) obj, (Executor) obj2, (b00) obj3, exc);
                break;
            default:
                vw0 vw0Var = (vw0) obj5;
                Context context = ((rw0) obj4).f11701d;
                b00 b00Var = (b00) obj3;
                Executor executor = (Executor) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                vw0Var.getClass();
                Iterator it = vw0Var.f13629a.iterator();
                while (it.hasNext()) {
                    if (((gx0) it.next()) instanceof gx0) {
                        Log.w("GetCredentialController", "Pre-u credman get flow failed for get sign in intent; retrying with gis flow");
                        new p00(context).m6373f(vw0Var, cancellationSignal, executor, b00Var);
                        break;
                    }
                }
                Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
                new i00(context).m3917f(vw0Var, cancellationSignal, executor, b00Var);
                break;
        }
    }

    public /* synthetic */ r00(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f11304a = i;
        this.f11308e = obj;
        this.f11309f = obj2;
        this.f11307d = obj3;
        this.f11306c = obj4;
        this.f11305b = obj5;
    }
}
