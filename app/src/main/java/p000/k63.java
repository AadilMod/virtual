package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k63 extends r63 {

    /* JADX INFO: renamed from: b */
    public final u73 f6642b;

    public k63(u73 u73Var) {
        super(1);
        this.f6642b = u73Var;
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: a */
    public final void mo4693a(Status status) {
        try {
            this.f6642b.m6475g(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: b */
    public final void mo4694b(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        StringBuilder sb = new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(localizedMessage);
        try {
            this.f6642b.m6475g(new Status(10, sb.toString(), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: c */
    public final void mo4695c(p53 p53Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = p53Var.f10162a;
        u73 u73Var = this.f6642b;
        map.put(u73Var, boolValueOf);
        u73Var.m1514a(new c73(p53Var, u73Var));
    }

    @Override // p000.r63
    /* JADX INFO: renamed from: d */
    public final void mo4696d(v53 v53Var) throws DeadObjectException {
        try {
            u73 u73Var = this.f6642b;
            InterfaceC0558l6 interfaceC0558l6 = v53Var.f13169b;
            u73Var.getClass();
            try {
                u73Var.mo1502f(interfaceC0558l6);
            } catch (DeadObjectException e) {
                u73Var.m6475g(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                u73Var.m6475g(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            mo4694b(e3);
        }
    }
}
