package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.NativeBridge;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class m63 {

    /* JADX INFO: renamed from: a */
    public static final ah2 f7640a = new ah2(0);

    /* JADX INFO: renamed from: b */
    public static Locale f7641b;

    /* JADX INFO: renamed from: a */
    public static String m5259a(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m5263e(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m5263e(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case NativeBridge.STR_DF_PROJECT /* 14 */:
            case 15:
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 22);
                sb.append("Unexpected error code ");
                sb.append(i);
                Log.e("GoogleApiAvailability", sb.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m5263e(context, "common_google_play_services_sign_in_failed_title");
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m5263e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m5260b(Context context, int i) {
        Resources resources = context.getResources();
        String strM5261c = m5261c(context);
        if (i == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, strM5261c);
        }
        if (i == 2) {
            return e20.m2510C(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, strM5261c);
        }
        if (i == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, strM5261c);
        }
        if (i == 5) {
            return m5262d(context, "common_google_play_services_invalid_account_text", strM5261c);
        }
        if (i == 7) {
            return m5262d(context, "common_google_play_services_network_error_text", strM5261c);
        }
        if (i == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, strM5261c);
        }
        if (i == 20) {
            return m5262d(context, "common_google_play_services_restricted_profile_text", strM5261c);
        }
        switch (i) {
            case 16:
                return m5262d(context, "common_google_play_services_api_unavailable_text", strM5261c);
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return m5262d(context, "common_google_play_services_sign_in_failed_text", strM5261c);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return resources.getString(R.string.common_google_play_services_updating_text, strM5261c);
            default:
                return resources.getString(R.string.common_google_play_services_unknown_issue, strM5261c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m5261c(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = w33.m8130a(context).f8298b;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m5262d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM5263e = m5263e(context, str);
        if (strM5263e == null) {
            strM5263e = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strM5263e, str2);
    }

    /* JADX INFO: renamed from: e */
    public static String m5263e(Context context, String str) {
        Resources resourcesForApplication;
        ah2 ah2Var = f7640a;
        synchronized (ah2Var) {
            try {
                Locale locale = context.getResources().getConfiguration().getLocales().get(0);
                if (!locale.equals(f7641b)) {
                    ah2Var.clear();
                    f7641b = locale;
                }
                String str2 = (String) ah2Var.get(str);
                if (str2 != null) {
                    return str2;
                }
                int i = tz0.f12579e;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication != null) {
                    int identifier = resourcesForApplication.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        StringBuilder sb = new StringBuilder(str.length() + 18);
                        sb.append("Missing resource: ");
                        sb.append(str);
                        Log.w("GoogleApiAvailability", sb.toString());
                    } else {
                        String string = resourcesForApplication.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            ah2Var.put(str, string);
                            return string;
                        }
                        StringBuilder sb2 = new StringBuilder(str.length() + 20);
                        sb2.append("Got empty resource: ");
                        sb2.append(str);
                        Log.w("GoogleApiAvailability", sb2.toString());
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
