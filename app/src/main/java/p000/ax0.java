package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class ax0 implements vj2 {

    /* JADX INFO: renamed from: a */
    public final TaskCompletionSource f1030a;

    public ax0(TaskCompletionSource taskCompletionSource) {
        this.f1030a = taskCompletionSource;
    }

    @Override // p000.vj2
    /* JADX INFO: renamed from: a */
    public final boolean mo743a(Exception exc) {
        return false;
    }

    @Override // p000.vj2
    /* JADX INFO: renamed from: b */
    public final boolean mo744b(C0946ve c0946ve) {
        int i = c0946ve.f13329b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.f1030a.trySetResult(c0946ve.f13328a);
        return true;
    }
}
