package p000;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class r63 {

    /* JADX INFO: renamed from: a */
    public final int f11385a;

    public r63(int i) {
        this.f11385a = i;
    }

    /* JADX INFO: renamed from: e */
    public static Status m6917e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo4693a(Status status);

    /* JADX INFO: renamed from: b */
    public abstract void mo4694b(Exception exc);

    /* JADX INFO: renamed from: c */
    public abstract void mo4695c(p53 p53Var, boolean z);

    /* JADX INFO: renamed from: d */
    public abstract void mo4696d(v53 v53Var);
}
