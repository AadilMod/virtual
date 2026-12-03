package p000;

import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import android.widget.Toast;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import com.aadil.virtual.ui.fragments.mods.AppData;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lv0 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7468a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7469b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7470c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f7471d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f7472e;

    public /* synthetic */ lv0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f7468a = i;
        this.f7469b = obj;
        this.f7470c = obj2;
        this.f7471d = obj3;
        this.f7472e = obj4;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f7468a;
        fu2 fu2Var = fu2.f4218a;
        Object obj2 = this.f7472e;
        Object obj3 = this.f7471d;
        Object obj4 = this.f7470c;
        Object obj5 = this.f7469b;
        switch (i) {
            case 0:
                AppData appData = (AppData) obj3;
                String str = (String) obj2;
                String strM5068i = (String) obj;
                ((o51) obj5).m5800w();
                Context applicationContext = ((ks0) obj4).getApplicationContext();
                if (strM5068i == null) {
                    strM5068i = li2.m5068i(appData.getName(), " ", str);
                }
                Toast.makeText(applicationContext, strM5068i, 1).show();
                break;
            default:
                CancellationSignal cancellationSignal = (CancellationSignal) obj5;
                rw0 rw0Var = (rw0) obj4;
                Context context = rw0Var.f11701d;
                Executor executor = (Executor) obj3;
                b00 b00Var = (b00) obj2;
                nw1 nw1Var = (nw1) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!x00.m8421a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    j00.m4325a(rw0Var.f11705h, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", nw1Var.f8716a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!x00.m8421a(cancellationSignal)) {
                            executor.execute(new q00(b00Var, 7));
                        }
                    }
                }
                break;
        }
        return fu2Var;
    }
}
