package p000;

import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.p001os.OutcomeReceiver;

/* JADX INFO: loaded from: classes.dex */
public final class m00 implements OutcomeReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ my0 f7570a;

    public m00(my0 my0Var, n00 n00Var) {
        this.f7570a = my0Var;
    }

    public final void onError(Throwable th) {
        GetCredentialException getCredentialExceptionM4757k = AbstractC0530kf.m4757k(th);
        getCredentialExceptionM4757k.getClass();
        String type = getCredentialExceptionM4757k.getType();
        type.getClass();
        this.f7570a.mo815i(yx0.m8979t(getCredentialExceptionM4757k.getMessage(), type));
    }

    public final void onResult(Object obj) {
        GetCredentialResponse getCredentialResponseM4760n = AbstractC0530kf.m4760n(obj);
        getCredentialResponseM4760n.getClass();
        Credential credential = getCredentialResponseM4760n.getCredential();
        credential.getClass();
        String type = credential.getType();
        type.getClass();
        Bundle data = credential.getData();
        data.getClass();
        this.f7570a.onResult(new xw0(k61.m4670d(type, data)));
    }
}
