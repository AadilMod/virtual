package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class g63 extends a73 {

    /* JADX INFO: renamed from: a */
    public final Context f4375a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ wy0 f4376b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g63(wy0 wy0Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.f4376b = wy0Var;
        this.f4375a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = xy0.f14628a;
        wy0 wy0Var = this.f4376b;
        Context context = this.f4375a;
        int iM8698c = wy0Var.m8698c(context, i2);
        int i3 = tz0.f12579e;
        if (iM8698c == 1 || iM8698c == 2 || iM8698c == 3 || iM8698c == 9) {
            Intent intentM8697a = wy0Var.m8697a(iM8698c, context, "n");
            wy0Var.m8411g(context, iM8698c, intentM8697a == null ? null : PendingIntent.getActivity(context, 0, intentM8697a, 201326592));
        }
    }
}
