package p000;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
public final class n63 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f8257b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8258c;

    public /* synthetic */ n63(Intent intent, Object obj, int i) {
        this.f8256a = i;
        this.f8257b = intent;
        this.f8258c = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m5562a() {
        int i = this.f8256a;
        Object obj = this.f8258c;
        Intent intent = this.f8257b;
        switch (i) {
            case 0:
                if (intent != null) {
                    ((GoogleApiActivity) obj).startActivityForResult(intent, 2);
                }
                break;
            default:
                if (intent != null) {
                    ((dc1) obj).startActivityForResult(intent, 2);
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
            try {
                m5562a();
            } catch (ActivityNotFoundException e) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
