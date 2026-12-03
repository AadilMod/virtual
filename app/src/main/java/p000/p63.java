package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class p63 extends a63 {

    /* JADX INFO: renamed from: b */
    public final f63 f10177b;

    /* JADX INFO: renamed from: c */
    public final TaskCompletionSource f10178c;

    /* JADX INFO: renamed from: d */
    public final ae0 f10179d;

    public p63(int i, f63 f63Var, TaskCompletionSource taskCompletionSource, ae0 ae0Var) {
        super(i);
        this.f10178c = taskCompletionSource;
        this.f10177b = f63Var;
        this.f10179d = ae0Var;
        if (i == 2 && f63Var.f9906b) {
            pt1.m6581o("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: a */
    public final void mo4693a(Status status) {
        this.f10179d.getClass();
        this.f10178c.trySetException(v41.m7891k(status));
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: b */
    public final void mo4694b(Exception exc) {
        this.f10178c.trySetException(exc);
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: c */
    public final void mo4695c(p53 p53Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = p53Var.f10163b;
        TaskCompletionSource taskCompletionSource = this.f10178c;
        map.put(taskCompletionSource, boolValueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new sy2(p53Var, taskCompletionSource));
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: d */
    public final void mo4696d(v53 v53Var) throws DeadObjectException {
        TaskCompletionSource taskCompletionSource = this.f10178c;
        try {
            f63 f63Var = this.f10177b;
            ((w62) f63Var.f3807d.f6220d).accept(v53Var.f13169b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            mo4693a(r63.m6917e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // p000.a63
    /* JADX INFO: renamed from: f */
    public final rj0[] mo100f(v53 v53Var) {
        return this.f10177b.f9905a;
    }

    @Override // p000.a63
    /* JADX INFO: renamed from: g */
    public final boolean mo101g(v53 v53Var) {
        return this.f10177b.f9906b;
    }

    @Override // p000.a63
    /* JADX INFO: renamed from: h */
    public final int mo102h(v53 v53Var) {
        return this.f10177b.f9907c;
    }
}
