package p000;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;

/* JADX INFO: renamed from: k9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0524k9 implements OnCompleteListener, OnFailureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6686a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vt0 f6687b;

    public /* synthetic */ C0524k9(vt0 vt0Var, int i) {
        this.f6686a = i;
        this.f6687b = vt0Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i = this.f6686a;
        vt0 vt0Var = this.f6687b;
        switch (i) {
            case 0:
                C0598m9.m5270b(vt0Var, task);
                break;
            case 1:
                task.getClass();
                s22 s22Var = task.isSuccessful() ? (s22) task.getResult() : null;
                if (s22Var == null || s22Var.f11784b.f4316b.f10828a.isEmpty()) {
                    C1015x9.INSTANCE.getClass();
                    C1015x9.m8495c(vt0Var);
                } else {
                    C1015x9.INSTANCE.getClass();
                    C1015x9.m8499g(s22Var, vt0Var);
                }
                break;
            default:
                task.getClass();
                if (task.isSuccessful()) {
                    try {
                        C1015x9.INSTANCE.getClass();
                        hm0 hm0VarM3758e = hm0.m3758e();
                        hm0VarM3758e.m3763b();
                        hm0VarM3758e.f5066a.getSharedPreferences("apps_list", 0).edit().putLong("lastServerWall", System.currentTimeMillis()).apply();
                        break;
                    } catch (Throwable unused) {
                    }
                    C1015x9 c1015x9 = C1015x9.INSTANCE;
                    Object result = task.getResult();
                    result.getClass();
                    c1015x9.getClass();
                    C1015x9.m8499g((s22) result, vt0Var);
                } else {
                    File file = C0661nz.f8742a;
                    Exception exception = task.getException();
                    File file2 = C0661nz.f8742a;
                    if (file2 != null) {
                        C0661nz.m5721S(file2, "SERVER", "Games list could not be loaded", exception);
                    }
                    try {
                        vt0Var.invoke(Boolean.FALSE);
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        vt0 vt0Var = this.f6687b;
        exc.getClass();
        C0661nz.f8748g = exc;
        vt0Var.invoke(Boolean.FALSE);
    }
}
