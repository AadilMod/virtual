package p000;

/* JADX INFO: loaded from: classes.dex */
public final class uw0 extends tw0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw0(CharSequence charSequence, int i) {
        super(charSequence, "android.credentials.GetCredentialException.TYPE_INTERRUPTED");
        switch (i) {
            case 1:
                super(charSequence, "androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION");
                break;
            case 2:
                super(charSequence, "android.credentials.GetCredentialException.TYPE_UNKNOWN");
                break;
            default:
                break;
        }
    }
}
