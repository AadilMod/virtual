package p000;

import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gx0 {

    /* JADX INFO: renamed from: a */
    public final Bundle f4717a;

    /* JADX INFO: renamed from: b */
    public final Bundle f4718b;

    /* JADX INFO: renamed from: c */
    public final Set f4719c;

    /* JADX INFO: renamed from: d */
    public final String f4720d;

    public gx0(String str) {
        Bundle bundleM7901z = v41.m7901z(str);
        Bundle bundleM7901z2 = v41.m7901z(str);
        this.f4717a = bundleM7901z;
        this.f4718b = bundleM7901z2;
        this.f4719c = lf0.f7215a;
        bundleM7901z.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", true);
        bundleM7901z2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", true);
        bundleM7901z.putInt("androidx.credentials.BUNDLE_KEY_TYPE_PRIORITY_VALUE", 2000);
        bundleM7901z2.putInt("androidx.credentials.BUNDLE_KEY_TYPE_PRIORITY_VALUE", 2000);
        this.f4720d = str;
        if (str.length() > 0) {
            return;
        }
        pt1.m6581o("serverClientId should not be empty");
        throw null;
    }
}
