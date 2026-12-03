package p000;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q00 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10615a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ b00 f10616b;

    public /* synthetic */ q00(b00 b00Var, int i) {
        this.f10615a = i;
        this.f10616b = b00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10615a;
        b00 b00Var = this.f10616b;
        switch (i) {
            case 0:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0$0(b00Var);
                break;
            case 1:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$0(b00Var);
                break;
            case 2:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$0$0(b00Var);
                break;
            case 3:
                b00Var.onResult(null);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$0$0(b00Var);
                break;
            case 5:
                b00Var.onResult(null);
                break;
            case 6:
                b00Var.onResult(null);
                break;
            case 7:
                b00Var.mo815i(new uw0("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", 2));
                break;
            default:
                b00Var.mo815i(new uw0("No provider data returned.", 2));
                break;
        }
    }
}
