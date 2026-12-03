package p000;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class h00 extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ j00 f4765b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h00(j00 j00Var, Handler handler, int i) {
        super(handler);
        this.f4764a = i;
        this.f4765b = j00Var;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        boolean z;
        boolean z2;
        String string;
        Bundle bundle2;
        xw0 xw0Var;
        int i2 = this.f4764a;
        j00 j00Var = this.f4765b;
        final int i3 = 0;
        int i4 = 2;
        switch (i2) {
            case 0:
                bundle.getClass();
                i00 i00Var = (i00) j00Var;
                if (j00.m4326b(bundle, new g00(2, j00.f5912a, e00.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, 0), i00Var.m3916e(), i00Var.m3915d(), i00Var.f5306g)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) bundle.getParcelable("RESULT_DATA");
                int i6 = j00.f5914c;
                if (i5 != i6) {
                    Log.w("BeginSignIn", "Returned request code " + i6 + " which  does not match what was given " + i5);
                    return;
                }
                C0782r c0782r = new C0782r(i00Var, i4);
                CancellationSignal cancellationSignal = i00Var.f5306g;
                if (i != -1) {
                    w52 w52Var = new w52();
                    w52Var.f13714a = new uw0(mb1.m5308l(i), 2);
                    if (i == 0) {
                        w52Var.f13714a = new qw0("activity is cancelled by the user.");
                    }
                    C0561l9 c0561l9 = new C0561l9(i4, c0782r, w52Var);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!x00.m8421a(cancellationSignal)) {
                        c0561l9.invoke();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
                try {
                    AbstractC0694on.m6238d(i00Var.f5303d);
                    xw0 xw0VarM3914c = i00Var.m3914c(i73.m3986c(intent));
                    CancellationSignal cancellationSignal2 = i00Var.f5306g;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal2)) {
                        return;
                    }
                    i00Var.m3916e().execute(new RunnableC0553l1(13, i00Var, xw0VarM3914c));
                    return;
                } catch (C0826s6 e) {
                    w52 w52Var2 = new w52();
                    w52Var2.f13714a = new uw0(e.getMessage(), 2);
                    if (e.getStatusCode() == 16) {
                        w52Var2.f13714a = new qw0(e.getMessage());
                    } else if (j00.f5913b.contains(Integer.valueOf(e.getStatusCode()))) {
                        w52Var2.f13714a = new uw0(e.getMessage(), 0);
                    }
                    CancellationSignal cancellationSignal3 = i00Var.f5306g;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal3)) {
                        return;
                    }
                    i00Var.m3916e().execute(new RunnableC0553l1(14, i00Var, w52Var2));
                    return;
                } catch (tw0 e2) {
                    CancellationSignal cancellationSignal4 = i00Var.f5306g;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal4)) {
                        return;
                    }
                    i00Var.m3916e().execute(new f00(i00Var, e2, i4));
                    return;
                } catch (Throwable th) {
                    uw0 uw0Var = new uw0(th.getMessage(), 2);
                    CancellationSignal cancellationSignal5 = i00Var.f5306g;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal5)) {
                        return;
                    }
                    i00Var.m3916e().execute(new RunnableC0553l1(15, i00Var, uw0Var));
                    return;
                }
            case 1:
                bundle.getClass();
                p00 p00Var = (p00) j00Var;
                if (j00.m4326b(bundle, new g00(2, j00.f5912a, e00.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, 1), p00Var.m6372e(), p00Var.m6371d(), p00Var.f10046g)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                int i8 = j00.f5914c;
                if (i7 != i8) {
                    Log.w("GetSignInIntent", "Returned request code " + i8 + " which  does not match what was given " + i7);
                    return;
                }
                C0782r c0782r2 = new C0782r(p00Var, 3);
                CancellationSignal cancellationSignal6 = p00Var.f10046g;
                if (i != -1) {
                    w52 w52Var3 = new w52();
                    w52Var3.f13714a = new uw0(mb1.m5308l(i), 2);
                    if (i == 0) {
                        w52Var3.f13714a = new qw0("activity is cancelled by the user.");
                    }
                    C0561l9 c0561l10 = new C0561l9(i4, c0782r2, w52Var3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!x00.m8421a(cancellationSignal6)) {
                        c0561l10.invoke();
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
                try {
                    AbstractC0694on.m6238d(p00Var.f10043d);
                    xw0 xw0VarM6370c = p00Var.m6370c(i73.m3986c(intent2));
                    CancellationSignal cancellationSignal7 = p00Var.f10046g;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal7)) {
                        return;
                    }
                    p00Var.m6372e().execute(new RunnableC0553l1(18, p00Var, xw0VarM6370c));
                    return;
                } catch (C0826s6 e3) {
                    w52 w52Var4 = new w52();
                    w52Var4.f13714a = new uw0(e3.getMessage(), 2);
                    if (e3.getStatusCode() == 16) {
                        w52Var4.f13714a = new qw0(e3.getMessage());
                    } else if (j00.f5913b.contains(Integer.valueOf(e3.getStatusCode()))) {
                        w52Var4.f13714a = new uw0(e3.getMessage(), 0);
                    }
                    CancellationSignal cancellationSignal8 = p00Var.f10046g;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal8)) {
                        return;
                    }
                    p00Var.m6372e().execute(new RunnableC0553l1(17, p00Var, w52Var4));
                    return;
                } catch (tw0 e4) {
                    CancellationSignal cancellationSignal9 = p00Var.f10046g;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal9)) {
                        return;
                    }
                    p00Var.m6372e().execute(new o00(p00Var, e4, 1));
                    return;
                } catch (Throwable th2) {
                    uw0 uw0Var2 = new uw0(th2.getMessage(), 2);
                    CancellationSignal cancellationSignal10 = p00Var.f10046g;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal10)) {
                        return;
                    }
                    p00Var.m6372e().execute(new RunnableC0553l1(20, p00Var, uw0Var2));
                    return;
                }
            default:
                bundle.getClass();
                g00 g00Var = new g00(2, j00.f5912a, e00.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, 2);
                rw0 rw0Var = (rw0) j00Var;
                Executor executor = rw0Var.f11703f;
                tw0 tw0VarM8979t = null;
                if (executor == null) {
                    mb1.m5284A("executor");
                    throw null;
                }
                b00 b00Var = rw0Var.f11702e;
                if (b00Var == null) {
                    mb1.m5284A("callback");
                    throw null;
                }
                if (j00.m4326b(bundle, g00Var, executor, b00Var, rw0Var.f11704g)) {
                    return;
                }
                int i9 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) yx0.m8969j(bundle, "RESULT_DATA", Intent.class);
                Executor executor2 = rw0Var.f11703f;
                if (executor2 == null) {
                    mb1.m5284A("executor");
                    throw null;
                }
                final b00 b00Var2 = rw0Var.f11702e;
                if (b00Var2 == null) {
                    mb1.m5284A("callback");
                    throw null;
                }
                CancellationSignal cancellationSignal11 = rw0Var.f11704g;
                int i10 = j00.f5914c;
                if (i9 != i10) {
                    Log.w("GetCredentialController", "Returned request code " + i10 + " which  does not match what was given " + i9);
                    return;
                }
                if (i != -1) {
                    final tw0 uw0Var3 = new uw0(mb1.m5308l(i), 2);
                    if (i == 0) {
                        uw0Var3 = new qw0("activity is cancelled by the user.");
                    }
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal11)) {
                        return;
                    }
                    executor2.execute(new Runnable() { // from class: a92
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11 = i3;
                            Object uw0Var4 = uw0Var3;
                            b00 b00Var3 = b00Var2;
                            switch (i11) {
                                case 0:
                                    b00Var3.mo815i(uw0Var4);
                                    break;
                                default:
                                    if (uw0Var4 == null) {
                                        uw0Var4 = new uw0("No provider data returned", 2);
                                    }
                                    b00Var3.mo815i(uw0Var4);
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (intent3 == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal11)) {
                        return;
                    }
                    executor2.execute(new q00(b00Var2, 8));
                    return;
                }
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 34) {
                    xw0Var = AbstractC0408h2.m3594b(intent3);
                } else {
                    Bundle bundleExtra = intent3.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                    xw0Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new xw0(k61.m4670d(string, bundle2));
                }
                if (xw0Var != null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (x00.m8421a(cancellationSignal11)) {
                        return;
                    }
                    executor2.execute(new bo0(15, b00Var2, xw0Var));
                    return;
                }
                if (i11 >= 34) {
                    tw0VarM8979t = AbstractC0408h2.m3593a(intent3);
                } else {
                    int i12 = tw0.f12554b;
                    Bundle bundleExtra2 = intent3.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                    if (bundleExtra2 != null) {
                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                        if (string2 == null) {
                            pt1.m6581o("Bundle was missing exception type.");
                            return;
                        }
                        tw0VarM8979t = yx0.m8979t(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    }
                }
                final tw0 tw0Var = tw0VarM8979t;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (x00.m8421a(cancellationSignal11)) {
                    return;
                }
                final int i13 = 1;
                executor2.execute(new Runnable() { // from class: a92
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i14 = i13;
                        Object uw0Var4 = tw0Var;
                        b00 b00Var3 = b00Var2;
                        switch (i14) {
                            case 0:
                                b00Var3.mo815i(uw0Var4);
                                break;
                            default:
                                if (uw0Var4 == null) {
                                    uw0Var4 = new uw0("No provider data returned", 2);
                                }
                                b00Var3.mo815i(uw0Var4);
                                break;
                        }
                    }
                });
                return;
        }
    }
}
