package p000;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzce;
import com.google.android.recaptcha.internal.zznm;
import com.google.android.recaptcha.internal.zznn;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import okhttp3.EventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xv2 implements OnFailureListener, Continuation, EventListener.Factory {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8658a() throws ud3 {
        throw new ud3();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8659b(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m8660c(int i, int i2, Throwable th) throws zzce {
        throw new zzce(i, i2, th);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8661d(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj.toString()));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m8662e(int i, Object obj, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m8663f(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m8664g(Object obj, long j) throws C0323es {
        throw new C0323es("Integer value " + j + obj);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m8665h(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m8666i(String str) throws vd3 {
        throw new vd3(str);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m8667j(Throwable th) {
        throw new C0961vt(13, th);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m8668k() throws zznm {
        throw new zznm("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m8669l(String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m8670m(String str) throws zznn {
        throw new zznn(str);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        exc.getClass();
        File file = C0661nz.f8742a;
        File file2 = C0661nz.f8742a;
        if (file2 == null) {
            return;
        }
        C0661nz.m5721S(file2, "SERVER", "Could not save the e-mail lookup", exc);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws Exception {
        if (task.isSuccessful()) {
            return (Void) task.getResult();
        }
        Exception exception = task.getException();
        if (exception instanceof ck2) {
            exception = jw2.m4608e(((ck2) exception).f1728a);
        } else if (exception instanceof fk2) {
            exception = jw2.m4608e(((fk2) exception).f4016a);
        }
        if (exception instanceof vm0) {
            throw exception;
        }
        throw new vm0(exception.getMessage(), um0.UNKNOWN, exception);
    }
}
