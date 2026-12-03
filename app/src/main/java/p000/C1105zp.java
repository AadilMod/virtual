package p000;

/* JADX INFO: renamed from: zp */
/* JADX INFO: loaded from: classes.dex */
public final class C1105zp extends Exception {
    public C1105zp(CharSequence charSequence, String str) {
        super(charSequence != null ? charSequence.toString() : null);
    }

    public C1105zp() {
        this("clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added", "androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION");
    }

    public C1105zp(String str) {
        this(str, "android.credentials.ClearCredentialStateException.TYPE_UNKNOWN");
    }
}
