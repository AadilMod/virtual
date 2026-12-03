package p000;

import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bp3 implements eq3, Continuation {

    /* JADX INFO: renamed from: a */
    public final Object f1376a;

    /* JADX INFO: renamed from: b */
    public final Object f1377b;

    public bp3(byte[] bArr, Provider provider) throws GeneralSecurityException {
        if (!xk1.m8579O(1)) {
            xv2.m8669l("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
            throw null;
        }
        this.f1376a = new SecretKeySpec(bArr, "AES");
        this.f1377b = provider;
    }

    /* JADX INFO: renamed from: a */
    public Object m1148a(mf3 mf3Var) throws GeneralSecurityException {
        za3 za3Var = (za3) this.f1376a;
        Class cls = ((fp3) this.f1377b).f4096a;
        ye3 ye3Var = mf3Var.f7757a;
        xo3 xo3Var = (xo3) ((Map) za3Var.f15362b).get(new dp3(ye3Var.getClass(), cls));
        if (xo3Var != null) {
            return xo3Var.f14532c.mo1127c(ye3Var);
        }
        throw new GeneralSecurityException(hl0.m3743h("No PrimitiveConstructor registered for key class ", ye3Var.getClass().getName(), " and primitive ", cls.getName()));
    }

    @Override // p000.eq3
    /* JADX INFO: renamed from: b */
    public byte[] mo1149b(byte[] bArr, int i) throws NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
        }
        Provider provider = (Provider) this.f1377b;
        SecretKeySpec secretKeySpec = (SecretKeySpec) this.f1376a;
        Mac mac = Mac.getInstance("AESCMAC", provider);
        mac.init(secretKeySpec);
        byte[] bArrDoFinal = mac.doFinal(bArr);
        return i == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, i);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Bundle bundle;
        va2 va2Var = (va2) this.f1376a;
        Bundle bundle2 = (Bundle) this.f1377b;
        va2Var.getClass();
        return (task.isSuccessful() && (bundle = (Bundle) task.getResult()) != null && bundle.containsKey("google.messenger")) ? va2Var.m7961b(bundle2).onSuccessTask(ExecutorC0413h7.f4856b, sg1.f11960b) : task;
    }

    public /* synthetic */ bp3(Object obj, Object obj2) {
        this.f1376a = obj;
        this.f1377b = obj2;
    }
}
