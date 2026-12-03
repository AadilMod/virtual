package p000;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vn0 {

    /* JADX INFO: renamed from: a */
    public final String f13458a;

    /* JADX INFO: renamed from: b */
    public final String f13459b;

    /* JADX INFO: renamed from: c */
    public final String f13460c;

    /* JADX INFO: renamed from: d */
    public final String f13461d;

    /* JADX INFO: renamed from: e */
    public final String f13462e;

    /* JADX INFO: renamed from: f */
    public final String f13463f;

    /* JADX INFO: renamed from: g */
    public final String f13464g;

    /* JADX INFO: renamed from: h */
    public final String f13465h;

    public vn0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = zk2.f15593a;
        do0.m2309l("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.f13459b = str;
        this.f13458a = str2;
        this.f13460c = str3;
        this.f13461d = str4;
        this.f13462e = str5;
        this.f13463f = str6;
        this.f13464g = str7;
        this.f13465h = str8;
    }

    /* JADX INFO: renamed from: a */
    public static vn0 m8018a(Context context) {
        ev1 ev1Var = new ev1(context);
        String strM2851x = ev1Var.m2851x("google_app_id");
        if (TextUtils.isEmpty(strM2851x)) {
            return null;
        }
        return new vn0(strM2851x, ev1Var.m2851x("google_api_key"), ev1Var.m2851x("firebase_database_url"), ev1Var.m2851x("ga_trackingId"), ev1Var.m2851x("gcm_defaultSenderId"), ev1Var.m2851x("google_storage_bucket"), ev1Var.m2851x("recaptcha_site_key"), ev1Var.m2851x("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vn0)) {
            return false;
        }
        vn0 vn0Var = (vn0) obj;
        return Objects.equals(this.f13459b, vn0Var.f13459b) && Objects.equals(this.f13458a, vn0Var.f13458a) && Objects.equals(this.f13460c, vn0Var.f13460c) && Objects.equals(this.f13461d, vn0Var.f13461d) && Objects.equals(this.f13462e, vn0Var.f13462e) && Objects.equals(this.f13463f, vn0Var.f13463f) && Objects.equals(this.f13464g, vn0Var.f13464g) && Objects.equals(this.f13465h, vn0Var.f13465h);
    }

    public final int hashCode() {
        return Objects.hash(this.f13459b, this.f13458a, this.f13460c, this.f13461d, this.f13462e, this.f13463f, this.f13464g, this.f13465h);
    }

    public final String toString() {
        te0 te0Var = new te0(this);
        te0Var.m7515h(this.f13459b, "applicationId");
        te0Var.m7515h(this.f13458a, "apiKey");
        te0Var.m7515h(this.f13460c, "databaseUrl");
        te0Var.m7515h(this.f13462e, "gcmSenderId");
        te0Var.m7515h(this.f13463f, "storageBucket");
        te0Var.m7515h(this.f13464g, "recaptchaSiteKey");
        te0Var.m7515h(this.f13465h, "projectId");
        return te0Var.toString();
    }
}
