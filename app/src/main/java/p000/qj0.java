package p000;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qj0 implements Continuation, OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f11000a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11001b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11002c;

    public /* synthetic */ qj0(Object obj, Object obj2, boolean z) {
        this.f11001b = obj;
        this.f11002c = obj2;
        this.f11000a = z;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        long jLongValue;
        Long lM3755A;
        gv0 gv0Var = (gv0) this.f11001b;
        String str = (String) this.f11002c;
        boolean z = this.f11000a;
        task.getClass();
        hv0 hv0Var = hv0.f5238a;
        boolean zM3887c = hv0.m3887c(gv0Var);
        s31 s31Var = gv0Var.f4700b;
        if (zM3887c) {
            s31Var.m7180G();
            gv0Var.m3520a();
            return;
        }
        if (task.isSuccessful()) {
            b40.INSTANCE.getClass();
            if (b40.m899g()) {
                Object objM7408b = ((t20) task.getResult()).m7408b();
                if (objM7408b instanceof Number) {
                    jLongValue = ((Number) objM7408b).longValue();
                } else {
                    jLongValue = (!(objM7408b instanceof String) || (lM3755A = hl2.m3755A(al2.m275d0((String) objM7408b).toString())) == null) ? 0L : lM3755A.longValue();
                }
                long jM904l = b40.m904l();
                if (jLongValue > 0 && jLongValue <= 300000 + jM904l && jM904l - jLongValue <= 259200000) {
                    gv0Var.m3521b(jLongValue + 259200000);
                    return;
                }
                s31Var.m7180G();
                if (z) {
                    Toast.makeText(gv0Var.f4699a, "Activation not found yet. Complete the link first.", 1).show();
                }
                hv0.m3888d(gv0Var, str);
                return;
            }
        }
        File file = C0661nz.f8742a;
        Exception exception = task.getException();
        File file2 = C0661nz.f8742a;
        if (file2 != null) {
            C0661nz.m5721S(file2, "SERVER", "Access check could not read the server", exception);
        }
        s31Var.m7180G();
        hv0.m3886b(gv0Var, str);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return (e20.m2509B() && ((Integer) task.getResult()).intValue() == 402) ? C0097c8.m1320d((Context) this.f11001b, (Intent) this.f11002c, this.f11000a).continueWith(new vz1(), new C0933v1(27)) : task;
    }
}
