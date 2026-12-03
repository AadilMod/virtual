package p000;

import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class l73 implements Runnable {

    /* JADX INFO: renamed from: c */
    public static final e31 f7111c = new e31("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: a */
    public final String f7112a;

    /* JADX INFO: renamed from: b */
    public final ek2 f7113b;

    public l73(String str) {
        do0.m2304g(str);
        this.f7112a = str;
        this.f7113b = new ek2(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        e31 e31Var = f7111c;
        Status status = Status.f1891m;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f7112a).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f1889e;
            } else {
                e31Var.m2578b("Unable to revoke access!", new Object[0]);
            }
            String str = "Response Code: " + responseCode;
            Object[] objArr = new Object[0];
            if (e31Var.f3318d <= 3) {
                e31Var.m2579c(str, objArr);
            }
        } catch (IOException e) {
            e31Var.m2578b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]);
        } catch (Exception e2) {
            e31Var.m2578b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]);
        }
        this.f7113b.m1517e(status);
    }
}
