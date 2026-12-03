package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class pw0 implements vj2 {

    /* JADX INFO: renamed from: a */
    public final ow2 f10537a;

    /* JADX INFO: renamed from: b */
    public final TaskCompletionSource f10538b;

    public pw0(ow2 ow2Var, TaskCompletionSource taskCompletionSource) {
        this.f10537a = ow2Var;
        this.f10538b = taskCompletionSource;
    }

    @Override // p000.vj2
    /* JADX INFO: renamed from: a */
    public final boolean mo743a(Exception exc) {
        this.f10538b.trySetException(exc);
        return true;
    }

    @Override // p000.vj2
    /* JADX INFO: renamed from: b */
    public final boolean mo744b(C0946ve c0946ve) {
        if (c0946ve.f13329b == 4 && !this.f10537a.m6363a(c0946ve)) {
            String str = c0946ve.f13330c;
            if (str != null) {
                this.f10538b.setResult(new C0566le(str, c0946ve.f13332e, c0946ve.f13333f));
                return true;
            }
            C0933v1.m7865l("Null token");
        }
        return false;
    }
}
