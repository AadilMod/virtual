package p000;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zm0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1045y2 f15607a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f15608b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ dn0 f15609c;

    public zm0(dn0 dn0Var, C1045y2 c1045y2, Activity activity) {
        this.f15609c = dn0Var;
        this.f15607a = c1045y2;
        this.f15608b = activity;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e9  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent intent;
        ResolveInfo resolveInfoResolveActivity;
        String scheme;
        C1045y2 c1045y2 = this.f15607a;
        String str = c1045y2.f14686a;
        dn0 dn0Var = this.f15609c;
        int i = 0;
        if (dn0Var.f3060q != null) {
            Log.isLoggable("FIAM.Display", 4);
            na0 na0Var = (na0) dn0Var.f3060q;
            if (!((C0097c8) na0Var.f8326h).m1335l()) {
                na0Var.m5590f("message click to metrics logger");
                new TaskCompletionSource().getTask();
            } else if (str == null) {
                na0Var.m5592i(en0.f3578c);
            } else {
                zx0.m9300q();
                C0655nt c0655nt = new C0655nt(new ma0(na0Var, c1045y2), i);
                if (!na0Var.f8319a) {
                    na0Var.m5588d();
                }
                na0.m5584h(c0655nt.m3518e(), ((ld2) na0Var.f8322d).f7194a);
            }
        }
        Uri uri = Uri.parse(str);
        Activity activity = this.f15608b;
        if (uri == null || (scheme = uri.getScheme()) == null || (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https"))) {
            intent = new Intent("android.intent.action.VIEW", uri);
            resolveInfoResolveActivity = activity.getPackageManager().resolveActivity(intent, 0);
            intent.addFlags(1073741824);
            intent.addFlags(268435456);
            if (resolveInfoResolveActivity != null) {
                activity.startActivity(intent);
            } else {
                yx0.m8973n("Device cannot resolve intent for: android.intent.action.VIEW");
            }
        } else {
            Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
            intent2.setPackage("com.android.chrome");
            List<ResolveInfo> listQueryIntentServices = activity.getPackageManager().queryIntentServices(intent2, 0);
            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                intent = new Intent("android.intent.action.VIEW", uri);
                resolveInfoResolveActivity = activity.getPackageManager().resolveActivity(intent, 0);
                intent.addFlags(1073741824);
                intent.addFlags(268435456);
                if (resolveInfoResolveActivity != null) {
                    activity.startActivity(intent);
                } else {
                    yx0.m8973n("Device cannot resolve intent for: android.intent.action.VIEW");
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.VIEW");
                if (!intent3.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle = new Bundle();
                    bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                    intent3.putExtras(bundle);
                }
                intent3.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent3.putExtras(new Bundle());
                intent3.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                intent3.addFlags(1073741824);
                intent3.addFlags(268435456);
                intent3.setData(uri);
                activity.startActivity(intent3, null);
            }
        }
        dn0Var.m2286c(activity);
        dn0Var.f3059p = null;
        dn0Var.f3060q = null;
    }
}
