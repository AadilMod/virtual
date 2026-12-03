package p000;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class wn3 {

    /* JADX INFO: renamed from: a */
    public final int f13985a;

    /* JADX INFO: renamed from: b */
    public final TaskCompletionSource f13986b = new TaskCompletionSource();

    /* JADX INFO: renamed from: c */
    public final int f13987c;

    /* JADX INFO: renamed from: d */
    public final Bundle f13988d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f13989e;

    public wn3(int i, int i2, Bundle bundle, int i3) {
        this.f13989e = i3;
        this.f13985a = i;
        this.f13987c = i2;
        this.f13988d = bundle;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8293a() {
        switch (this.f13989e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8294b(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(toString().length() + 16 + String.valueOf(bundle).length());
        }
        this.f13986b.setResult(bundle);
    }

    /* JADX INFO: renamed from: c */
    public final void m8295c(tm0 tm0Var) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(toString().length() + 14 + tm0Var.toString().length());
        }
        this.f13986b.setException(tm0Var);
    }

    public final String toString() {
        int i = this.f13987c;
        int length = String.valueOf(i).length();
        int i2 = this.f13985a;
        int length2 = String.valueOf(i2).length();
        boolean zM8293a = m8293a();
        StringBuilder sb = new StringBuilder(length + 19 + length2 + 8 + String.valueOf(zM8293a).length() + 1);
        sb.append("Request { what=");
        sb.append(i);
        sb.append(" id=");
        sb.append(i2);
        sb.append(" oneWay=");
        sb.append(zM8293a);
        sb.append("}");
        return sb.toString();
    }
}
