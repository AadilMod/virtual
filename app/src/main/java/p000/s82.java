package p000;

import android.content.res.Resources;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.internal.C0144b;
import com.google.android.gms.identitycredentials.internal.IIdentityCredentialService;
import com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p000.C0248cq;
import p000.e20;

/* JADX INFO: loaded from: classes.dex */
public final class s82 implements fo1, ie2, qf0, InterfaceC0823s3, tu1, fc3, OnFailureListener, Continuation, w62 {

    /* JADX INFO: renamed from: a */
    public Object f11874a;

    public /* synthetic */ s82(Object obj) {
        this.f11874a = obj;
    }

    @Override // p000.tu1
    /* JADX INFO: renamed from: a */
    public void mo7229a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f11874a)) {
            ((ByteBuffer) this.f11874a).position(0);
            messageDigest.update(((ByteBuffer) this.f11874a).putInt(num.intValue()).array());
        }
    }

    @Override // p000.w62
    public void accept(Object obj, Object obj2) throws RemoteException {
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        C0042aq c0042aq = (C0042aq) this.f11874a;
        IdentityCredentialBaseCallbacks identityCredentialBaseCallbacks = new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$clearCredentialState$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onClearCredentialState(Status status, C0248cq c0248cq) {
                status.getClass();
                e20.m2526S(status, c0248cq, taskCompletionSource);
            }
        };
        IIdentityCredentialService iIdentityCredentialService = (IIdentityCredentialService) ((C0144b) obj).m5869i();
        C0901u6 c0901u6 = new C0901u6(new C1072yt(-1, -1, 0, true), false);
        c0901u6.f12659c = false;
        iIdentityCredentialService.clearCredentialState(identityCredentialBaseCallbacks, c0042aq, c0901u6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p000.qf0
    /* JADX INFO: renamed from: g */
    public boolean mo1331g(Object obj, File file, xu1 xu1Var) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        cw1 cw1Var = (cw1) this.f11874a;
        byte[] bArr = (byte[]) cw1Var.m2040g(65536, byte[].class);
        boolean z = false;
        ?? r1 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        r1 = -1;
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (IOException unused) {
                        fileOutputStream = fileOutputStream2;
                        Log.isLoggable("StreamEncoder", 3);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        cw1Var.m2053y(bArr);
                        r1 = fileOutputStream;
                    } catch (Throwable th) {
                        th = th;
                        r1 = fileOutputStream2;
                        if (r1 != 0) {
                            try {
                                r1.close();
                            } catch (IOException unused3) {
                            }
                        }
                        cw1Var.m2053y(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                cw1Var.m2053y(bArr);
                z = true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused5) {
        }
        return z;
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ void mo821l(cc3 cc3Var) {
        ((fc3) this.f11874a).mo821l((pc3) cc3Var);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        long j;
        if (exc instanceof tn0) {
            e31 e31Var = te3.f12361f;
            e31Var.m2580d("Failure to refresh token; scheduling refresh after failure", new Object[0]);
            te3 te3Var = (te3) ((io1) this.f11874a).f5686c;
            int i = (int) te3Var.f12364c;
            if (i == 30 || i == 60 || i == 120 || i == 240 || i == 480) {
                long j2 = te3Var.f12364c;
                j = j2 + j2;
            } else {
                j = i != 960 ? 30L : 960L;
            }
            te3Var.f12364c = j;
            te3Var.f12363b = (te3Var.f12364c * 1000) + System.currentTimeMillis();
            e31Var.m2580d(ky2.m4902c("Scheduling refresh for ", te3Var.f12363b), new Object[0]);
            te3Var.f12365d.postDelayed(te3Var.f12366e, te3Var.f12364c * 1000);
        }
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new C0526kb((Resources) this.f11874a, gu2.f4695b);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        f40 f40Var = (f40) this.f11874a;
        if (task.isSuccessful()) {
            return f40Var.mo1355S((String) task.getResult());
        }
        Exception exception = task.getException();
        do0.m2306i(exception);
        Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + exception.getMessage() + "\n\n Failing open with a fake token.");
        return f40Var.mo1355S("NO_RECAPTCHA");
    }

    @Override // p000.fc3
    public void zza(String str) {
        ((fc3) this.f11874a).zza(str);
    }
}
