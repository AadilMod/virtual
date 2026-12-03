package p000;

import android.content.Intent;
import android.view.View;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lf2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7221a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pf2 f7222b;

    public /* synthetic */ lf2(pf2 pf2Var, int i) {
        this.f7221a = i;
        this.f7222b = pf2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MainActivity mainActivity;
        int i = this.f7221a;
        pf2 pf2Var = this.f7222b;
        switch (i) {
            case 0:
                bs0 bs0Var = pf2Var.f10307h0;
                int i2 = LoginActivity.f1818K;
                Intent intentPutExtra = new Intent(pf2Var.m3841R(), (Class<?>) LoginActivity.class).putExtra("mode", 1);
                intentPutExtra.getClass();
                bs0Var.mo1190a(intentPutExtra);
                break;
            case 1:
                ks0 ks0VarM3852m = pf2Var.m3852m();
                mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                if (mainActivity != null) {
                    mainActivity.m1486s(new jv2(), "upgrade");
                }
                break;
            default:
                ks0 ks0VarM3852m2 = pf2Var.m3852m();
                mainActivity = ks0VarM3852m2 instanceof MainActivity ? (MainActivity) ks0VarM3852m2 : null;
                if (mainActivity != null) {
                    mainActivity.m1486s(new qm2(), "sub");
                }
                break;
        }
    }
}
