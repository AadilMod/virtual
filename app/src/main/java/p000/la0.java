package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class la0 implements ku0, InterfaceC1112zw {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TaskCompletionSource f7157a;

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        this.f7157a.setResult(obj);
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        boolean z = th instanceof Exception;
        TaskCompletionSource taskCompletionSource = this.f7157a;
        if (z) {
            taskCompletionSource.setException((Exception) th);
        } else {
            taskCompletionSource.setException(new RuntimeException(th));
        }
        return dk1.f3026a;
    }
}
