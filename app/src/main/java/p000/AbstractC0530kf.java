package p000;

import android.credentials.ClearCredentialStateException;
import android.credentials.ClearCredentialStateRequest;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialRequest;
import android.credentials.GetCredentialResponse;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.os.Bundle;

/* JADX INFO: renamed from: kf */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0530kf {
    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m4744B() {
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m4746D() {
    }

    /* JADX INFO: renamed from: c */
    public static /* bridge */ /* synthetic */ ClearCredentialStateException m4749c(Throwable th) {
        return (ClearCredentialStateException) th;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ClearCredentialStateRequest m4750d(Bundle bundle) {
        return new ClearCredentialStateRequest(bundle);
    }

    /* JADX INFO: renamed from: f */
    public static /* bridge */ /* synthetic */ CredentialManager m4752f(Object obj) {
        return (CredentialManager) obj;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ CredentialOption.Builder m4755i(Bundle bundle, Bundle bundle2) {
        return new CredentialOption.Builder("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle, bundle2);
    }

    /* JADX INFO: renamed from: k */
    public static /* bridge */ /* synthetic */ GetCredentialException m4757k(Throwable th) {
        return (GetCredentialException) th;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ GetCredentialRequest.Builder m4758l(Bundle bundle) {
        return new GetCredentialRequest.Builder(bundle);
    }

    /* JADX INFO: renamed from: n */
    public static /* bridge */ /* synthetic */ GetCredentialResponse m4760n(Object obj) {
        return (GetCredentialResponse) obj;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m4766t() {
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ Gainmap m4772z(Bitmap bitmap) {
        return new Gainmap(bitmap);
    }
}
