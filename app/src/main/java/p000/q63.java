package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class q63 extends a63 {

    /* JADX INFO: renamed from: b */
    public final TaskCompletionSource f10736b;

    public q63(ge1 ge1Var, TaskCompletionSource taskCompletionSource) {
        super(4);
        this.f10736b = taskCompletionSource;
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: a */
    public final void mo4693a(Status status) {
        this.f10736b.trySetException(new C0826s6(status));
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: b */
    public final void mo4694b(Exception exc) {
        this.f10736b.trySetException(exc);
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: d */
    public final void mo4696d(v53 v53Var) throws DeadObjectException {
        try {
            m6659i(v53Var);
        } catch (DeadObjectException e) {
            mo4693a(r63.m6917e(e));
            throw e;
        } catch (RemoteException e2) {
            mo4693a(r63.m6917e(e2));
        } catch (RuntimeException e3) {
            this.f10736b.trySetException(e3);
        }
    }

    @Override // p000.a63
    /* JADX INFO: renamed from: f */
    public final rj0[] mo100f(v53 v53Var) {
        if (v53Var.f13173f.get(null) == null) {
            return null;
        }
        qm0.m6792b();
        return null;
    }

    @Override // p000.a63
    /* JADX INFO: renamed from: g */
    public final boolean mo101g(v53 v53Var) {
        if (v53Var.f13173f.get(null) == null) {
            return false;
        }
        qm0.m6792b();
        return false;
    }

    @Override // p000.a63
    /* JADX INFO: renamed from: h */
    public final int mo102h(v53 v53Var) {
        if (v53Var.f13173f.get(null) == null) {
            return -1;
        }
        qm0.m6792b();
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final void m6659i(v53 v53Var) {
        if (v53Var.f13173f.remove(null) == null) {
            this.f10736b.trySetResult(Boolean.FALSE);
        } else {
            qm0.m6792b();
        }
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ void mo4695c(p53 p53Var, boolean z) {
    }
}
