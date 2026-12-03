package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.blockstore.restorecredential.internal.C0124c;
import com.google.android.gms.identitycredentials.internal.C0144b;

/* JADX INFO: loaded from: classes.dex */
public final class g71 extends AbstractC0449i6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4384a;

    public /* synthetic */ g71(int i) {
        this.f4384a = i;
    }

    @Override // p000.AbstractC0449i6
    /* JADX INFO: renamed from: a */
    public InterfaceC0558l6 mo3278a(Context context, Looper looper, C0359fr c0359fr, Object obj, yy0 yy0Var, zy0 zy0Var) {
        switch (this.f4384a) {
            case 2:
                c0359fr.getClass();
                Integer num = c0359fr.f4173f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new tg2(context, looper, c0359fr, bundle, yy0Var, zy0Var);
            case 3:
                throw li2.m5064e(obj);
            case 4:
            case 5:
            case 7:
            default:
                return super.mo3278a(context, looper, c0359fr, obj, yy0Var, zy0Var);
            case 6:
                return new q73(context, looper, c0359fr, (p73) obj, yy0Var, zy0Var);
            case 8:
                return new r73(context, looper, c0359fr, (GoogleSignInOptions) obj, yy0Var, zy0Var);
        }
    }

    @Override // p000.AbstractC0449i6
    /* JADX INFO: renamed from: b */
    public InterfaceC0558l6 mo3279b(Context context, Looper looper, C0359fr c0359fr, Object obj, yy0 yy0Var, zy0 zy0Var) {
        switch (this.f4384a) {
            case 0:
                context.getClass();
                looper.getClass();
                c0359fr.getClass();
                ((C0484j6) obj).getClass();
                return new C0144b(context, looper, 352, c0359fr, yy0Var, zy0Var, 0);
            case 1:
                context.getClass();
                looper.getClass();
                c0359fr.getClass();
                ((C0484j6) obj).getClass();
                return new C0124c(context, looper, 381, c0359fr, yy0Var, zy0Var, 0);
            case 2:
            case 3:
            case 6:
            case 8:
            default:
                return super.mo3279b(context, looper, c0359fr, obj, yy0Var, zy0Var);
            case 4:
                return new t53(context, looper, 449, c0359fr, yy0Var, zy0Var, 0);
            case 5:
                return new d73(context, looper, c0359fr, (sp2) obj, yy0Var, zy0Var);
            case 7:
                return new j73(context, looper, c0359fr, yy0Var, zy0Var);
            case 9:
                return new uh3(context, looper, 457, c0359fr, yy0Var, zy0Var, 0);
            case 10:
                return new jk3(context, looper, 224, c0359fr, yy0Var, zy0Var, 0);
        }
    }
}
