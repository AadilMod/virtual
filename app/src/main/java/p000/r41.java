package p000;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r41 implements OnSuccessListener, OnFailureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zj1 f11358a;

    public /* synthetic */ r41(zj1 zj1Var) {
        this.f11358a = zj1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        zj1 zj1Var = this.f11358a;
        zj1Var.onError(exc);
        zj1Var.mo2746a();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ra0 ra0Var;
        zj1 zj1Var = this.f11358a;
        Object obj2 = zj1Var.get();
        ua0 ua0Var = ua0.f12714a;
        if (obj2 != ua0Var && (ra0Var = (ra0) zj1Var.getAndSet(ua0Var)) != ua0Var) {
            pk1 pk1Var = (pk1) zj1Var.f15568b;
            try {
                if (obj == null) {
                    pk1Var.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    pk1Var.onSuccess(obj);
                }
                if (ra0Var != null) {
                    ra0Var.mo724c();
                }
            } catch (Throwable th) {
                if (ra0Var != null) {
                    ra0Var.mo724c();
                }
                throw th;
            }
        }
        zj1Var.mo2746a();
    }
}
