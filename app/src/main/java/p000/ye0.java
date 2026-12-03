package p000;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ye0 extends he0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14917a = 0;

    /* JADX INFO: renamed from: b */
    public final WeakReference f14918b;

    public ye0(nn2 nn2Var) {
        this.f14918b = new WeakReference(nn2Var);
    }

    @Override // p000.he0
    /* JADX INFO: renamed from: a */
    public void mo3688a() {
        switch (this.f14917a) {
            case 1:
                nn2 nn2Var = (nn2) this.f14918b.get();
                if (nn2Var != null) {
                    nn2Var.m5653c();
                }
                break;
        }
    }

    @Override // p000.he0
    /* JADX INFO: renamed from: b */
    public final void mo3689b() {
        int i = this.f14917a;
        WeakReference weakReference = this.f14918b;
        switch (i) {
            case 0:
                ze0.m9137a((EditText) weakReference.get(), 1);
                break;
            default:
                nn2 nn2Var = (nn2) weakReference.get();
                if (nn2Var != null) {
                    nn2Var.m5653c();
                }
                break;
        }
    }

    public ye0(EditText editText) {
        this.f14918b = new WeakReference(editText);
    }
}
