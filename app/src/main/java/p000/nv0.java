package p000;

import android.content.Context;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nv0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8699a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8700b;

    public /* synthetic */ nv0(Object obj, int i) {
        this.f8699a = i;
        this.f8700b = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m5695a(FirebaseAuth firebaseAuth) {
        int i = this.f8699a;
        Object obj = this.f8700b;
        switch (i) {
            case 0:
                wv0 wv0Var = (wv0) obj;
                firebaseAuth.getClass();
                if (wv0Var.m3861v()) {
                    wv0Var.m8360Z();
                }
                break;
            case 1:
                j61 j61Var = (j61) obj;
                firebaseAuth.getClass();
                if (j61Var.m3861v()) {
                    j61Var.m4388X();
                }
                break;
            case 2:
                MainActivity mainActivity = (MainActivity) obj;
                int i2 = MainActivity.f1823M;
                firebaseAuth.getClass();
                x03 x03Var = x03.INSTANCE;
                va3 va3VarM1721e = firebaseAuth.m1721e();
                String str = va3VarM1721e != null ? va3VarM1721e.f13240b.f4863a : null;
                x03Var.getClass();
                x03.m8436d(str);
                if (firebaseAuth.m1721e() == null) {
                    Context applicationContext = mainActivity.getApplicationContext();
                    applicationContext.getClass();
                    xk1.m8569D(applicationContext);
                }
                mainActivity.m1488u();
                break;
            case 3:
                mo1 mo1Var = (mo1) obj;
                firebaseAuth.getClass();
                if (mo1Var.m3861v()) {
                    mo1Var.m5390Y();
                }
                break;
            default:
                firebaseAuth.getClass();
                ((pf2) obj).m6474Y();
                break;
        }
    }
}
