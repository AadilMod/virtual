package p000;

import android.content.Context;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.internal.p004authapi.C0153b;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class p00 extends j00 {

    /* JADX INFO: renamed from: d */
    public final Context f10043d;

    /* JADX INFO: renamed from: e */
    public b00 f10044e;

    /* JADX INFO: renamed from: f */
    public Executor f10045f;

    /* JADX INFO: renamed from: g */
    public CancellationSignal f10046g;

    /* JADX INFO: renamed from: h */
    public final h00 f10047h;

    public p00(Context context) {
        context.getClass();
        this.f10043d = context;
        this.f10047h = new h00(this, new Handler(Looper.getMainLooper()), 1);
    }

    /* JADX INFO: renamed from: c */
    public final xw0 m6370c(ug2 ug2Var) throws uw0 {
        String str = ug2Var.f12793m;
        lz0 lz0Var = null;
        if (str != null) {
            String str2 = ug2Var.f12787a;
            str2.getClass();
            String str3 = ug2Var.f12788b;
            String str4 = str3 != null ? str3 : null;
            String str5 = ug2Var.f12789c;
            String str6 = str5 != null ? str5 : null;
            String str7 = ug2Var.f12790d;
            String str8 = str7 != null ? str7 : null;
            String str9 = ug2Var.f12794n;
            String str10 = str9 != null ? str9 : null;
            Uri uri = ug2Var.f12791e;
            lz0Var = new lz0(str2, str, str4, str8, str6, uri != null ? uri : null, str10);
        } else {
            Log.w("GetSignInIntent", "Credential returned but no google Id found");
        }
        if (lz0Var != null) {
            return new xw0(lz0Var);
        }
        throw new uw0("When attempting to convert get response, null credential found", 2);
    }

    /* JADX INFO: renamed from: d */
    public final b00 m6371d() {
        b00 b00Var = this.f10044e;
        if (b00Var != null) {
            return b00Var;
        }
        mb1.m5284A("callback");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final Executor m6372e() {
        Executor executor = this.f10045f;
        if (executor != null) {
            return executor;
        }
        mb1.m5284A("executor");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final void m6373f(vw0 vw0Var, CancellationSignal cancellationSignal, Executor executor, b00 b00Var) {
        vw0Var.getClass();
        b00Var.getClass();
        executor.getClass();
        this.f10046g = cancellationSignal;
        this.f10044e = b00Var;
        this.f10045f = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (x00.m8421a(cancellationSignal)) {
            return;
        }
        try {
            List list = vw0Var.f13629a;
            int i = 1;
            if (list.size() != 1) {
                throw new zw0("GetSignInWithGoogleOption cannot be combined with other options.");
            }
            Object obj = list.get(0);
            obj.getClass();
            String str = ((gx0) obj).f4720d;
            do0.m2306i(str);
            i73 i73VarM6238d = AbstractC0694on.m6238d(this.f10043d);
            fx0 fx0Var = new fx0(str, null, i73VarM6238d.f5413l, null, false, 0);
            C0497jj c0497jjM6286a = op2.m6286a();
            c0497jjM6286a.f6221e = new rj0[]{ye3.f14927f};
            c0497jjM6286a.f6220d = new C0153b(i73VarM6238d, fx0Var, i);
            c0497jjM6286a.f6218b = 1555;
            int i2 = 5;
            i73VarM6238d.m7851b(0, c0497jjM6286a.m4487a()).addOnSuccessListener(new C1084z4(new f11(i2, cancellationSignal, this), 6)).addOnFailureListener(new C0058b5(i2, this, cancellationSignal));
        } catch (zw0 e) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (x00.m8421a(cancellationSignal)) {
                return;
            }
            m6372e().execute(new RunnableC0553l1(19, this, e));
        }
    }
}
