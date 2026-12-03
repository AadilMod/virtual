package p000;

import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Parcel;
import android.os.ResultReceiver;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class j00 {

    /* JADX INFO: renamed from: a */
    public static final e00 f5912a = new e00();

    /* JADX INFO: renamed from: b */
    public static final Set f5913b = k61.m4683u(7, 20);

    /* JADX INFO: renamed from: c */
    public static final int f5914c = 1;

    /* JADX INFO: renamed from: a */
    public static void m4325a(ResultReceiver resultReceiver, Intent intent, String str) {
        resultReceiver.getClass();
        intent.putExtra("TYPE", str);
        intent.putExtra("ACTIVITY_REQUEST_CODE", f5914c);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.getClass();
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        intent.putExtra("RESULT_RECEIVER", resultReceiver2);
        intent.setFlags(65536);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4326b(Bundle bundle, ju0 ju0Var, Executor executor, b00 b00Var, CancellationSignal cancellationSignal) {
        if (!bundle.getBoolean("FAILURE_RESPONSE")) {
            return false;
        }
        Object objInvoke = ju0Var.invoke(bundle.getString("EXCEPTION_TYPE"), bundle.getString("EXCEPTION_MESSAGE"));
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (x00.m8421a(cancellationSignal)) {
            return true;
        }
        executor.execute(new RunnableC0553l1(16, b00Var, objInvoke));
        return true;
    }
}
