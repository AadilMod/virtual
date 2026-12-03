package p000;

import android.content.Context;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v03 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13076a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ mu0 f13077b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13078c;

    public /* synthetic */ v03(mu0 mu0Var, Object obj, int i) {
        this.f13076a = i;
        this.f13077b = mu0Var;
        this.f13078c = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f13076a) {
            case 0:
                x03.m8433a((ev0) this.f13077b, (Context) this.f13078c, task);
                break;
            default:
                C0613mo c0613mo = (C0613mo) this.f13077b;
                y30 y30Var = (y30) this.f13078c;
                task.getClass();
                if (!task.isSuccessful()) {
                    File file = C0661nz.f8742a;
                    Exception exception = task.getException();
                    File file2 = C0661nz.f8742a;
                    if (file2 != null) {
                        C0661nz.m5721S(file2, "SERVER", "Device reset request failed", exception);
                    }
                    c0613mo.invoke(Boolean.FALSE);
                } else {
                    y30Var.m8723b("deviceReset").m8726e(Boolean.TRUE).addOnCompleteListener(new ij1(c0613mo, 16));
                }
                break;
        }
    }
}
