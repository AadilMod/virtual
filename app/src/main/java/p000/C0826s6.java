package p000;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: s6 */
/* JADX INFO: loaded from: classes.dex */
public class C0826s6 extends Exception {

    @Deprecated
    protected final Status mStatus;

    public C0826s6(Status status) {
        int i = status.f1894a;
        String str = status.f1895b;
        str = str == null ? "" : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2 + String.valueOf(str).length());
        sb.append(i);
        sb.append(": ");
        sb.append(str);
        super(sb.toString());
        this.mStatus = status;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.f1894a;
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.f1895b;
    }
}
