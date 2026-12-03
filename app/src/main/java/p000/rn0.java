package p000;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rn0 implements OnSuccessListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11602a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirebaseMessaging f11603b;

    public /* synthetic */ rn0(FirebaseMessaging firebaseMessaging, int i) {
        this.f11602a = i;
        this.f11603b = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i = this.f11602a;
        FirebaseMessaging firebaseMessaging = this.f11603b;
        switch (i) {
            case 0:
                yr2 yr2Var = (yr2) obj;
                if (firebaseMessaging.f2464f.m8766k()) {
                    yr2Var.m8933e();
                }
                break;
            default:
                C0922ur c0922ur = (C0922ur) obj;
                if (c0922ur != null) {
                    wx0.m8370F(c0922ur.f12955a);
                    firebaseMessaging.m1749e();
                }
                break;
        }
    }
}
