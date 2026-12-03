package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class i73 extends uy0 {

    /* JADX INFO: renamed from: m */
    public static final C0097c8 f5412m = new C0097c8("Auth.Api.Identity.SignIn.API", new g71(7), new vg3(8));

    /* JADX INFO: renamed from: l */
    public final String f5413l;

    public i73(Context context, y73 y73Var) {
        super(context, f5412m, y73Var, ty0.f12569c);
        this.f5413l = k73.m4700a();
    }

    /* JADX INFO: renamed from: c */
    public static ug2 m3986c(Intent intent) throws C0826s6 {
        Status status = Status.f1891m;
        if (intent == null) {
            throw new C0826s6(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : do0.m2310m(byteArrayExtra, creator));
        if (status2 == null) {
            throw new C0826s6(Status.f1893o);
        }
        if (!status2.m1513c()) {
            throw new C0826s6(status2);
        }
        Parcelable.Creator<ug2> creator2 = ug2.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        ug2 ug2Var = (ug2) (byteArrayExtra2 != null ? do0.m2310m(byteArrayExtra2, creator2) : null);
        if (ug2Var != null) {
            return ug2Var;
        }
        throw new C0826s6(status);
    }
}
