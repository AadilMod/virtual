package p000;

import android.content.Context;
import android.credentials.CredentialManager;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialRequest;
import android.credentials.GetCredentialResponse;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.p001os.OutcomeReceiver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class n00 implements d00 {

    /* JADX INFO: renamed from: a */
    public final CredentialManager f8116a;

    public n00(Context context) {
        this.f8116a = AbstractC0530kf.m4752f(context.getSystemService("credential"));
    }

    @Override // p000.d00
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.f8116a != null;
    }

    @Override // p000.d00
    public final void onClearCredential(C0079bq c0079bq, CancellationSignal cancellationSignal, Executor executor, b00 b00Var) {
        sg1 sg1Var = (sg1) b00Var;
        CredentialManager credentialManager = this.f8116a;
        if (credentialManager == null) {
            sg1Var.mo815i(new C1105zp("Your device doesn't support credential manager", "androidx.credentials.TYPE_CLEAR_CREDENTIAL_UNSUPPORTED_EXCEPTION"));
            return;
        }
        l00 l00Var = new l00();
        credentialManager.getClass();
        AbstractC0530kf.m4746D();
        credentialManager.clearCredentialState(AbstractC0530kf.m4750d(new Bundle()), null, executor, l00Var);
    }

    @Override // p000.d00
    public final void onGetCredential(Context context, vw0 vw0Var, CancellationSignal cancellationSignal, Executor executor, b00 b00Var) {
        my0 my0Var = (my0) b00Var;
        CredentialManager credentialManager = this.f8116a;
        if (credentialManager == null) {
            my0Var.mo815i(new zw0("Your device doesn't support credential manager"));
            return;
        }
        m00 m00Var = new m00(my0Var, this);
        credentialManager.getClass();
        AbstractC0530kf.m4766t();
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builderM4758l = AbstractC0530kf.m4758l(bundle);
        for (gx0 gx0Var : vw0Var.f13629a) {
            AbstractC0530kf.m4744B();
            gx0Var.getClass();
            builderM4758l.addCredentialOption(AbstractC0530kf.m4755i(gx0Var.f4717a, gx0Var.f4718b).setIsSystemProviderRequired(true).setAllowedProviders(gx0Var.f4719c).build());
        }
        GetCredentialRequest getCredentialRequestBuild = builderM4758l.build();
        getCredentialRequestBuild.getClass();
        credentialManager.getCredential(context, getCredentialRequestBuild, (CancellationSignal) null, executor, (OutcomeReceiver<GetCredentialResponse, GetCredentialException>) m00Var);
    }
}
