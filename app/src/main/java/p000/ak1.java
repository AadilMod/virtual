package p000;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ak1 extends xj1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f297a;

    /* JADX INFO: renamed from: b */
    public final Object f298b;

    public /* synthetic */ ak1(Object obj, int i) {
        this.f297a = i;
        this.f298b = obj;
    }

    @Override // p000.xj1
    /* JADX INFO: renamed from: c */
    public final void mo234c(pk1 pk1Var) {
        int i = this.f297a;
        Object obj = this.f298b;
        switch (i) {
            case 0:
                zj1 zj1Var = new zj1(pk1Var);
                pk1Var.mo2747b(zj1Var);
                try {
                    C0058b5 c0058b5 = (C0058b5) obj;
                    Task task = (Task) c0058b5.f1143b;
                    Executor executor = (Executor) c0058b5.f1144c;
                    task.addOnSuccessListener(executor, new r41(zj1Var));
                    task.addOnFailureListener(executor, new r41(zj1Var));
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    zj1Var.onError(th);
                    return;
                }
                break;
            default:
                ((AbstractC0398gt) obj).m3516c(new kk1(pk1Var, 0));
                break;
        }
    }
}
