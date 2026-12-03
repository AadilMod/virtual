package p000;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class qz0 {

    /* JADX INFO: renamed from: a */
    public static final Map f11285a = ui1.m7722S(new wv1("BadAuthentication", "Google rejected the saved sign-in of this account. Usually: the device check-in of the slot was not done (request sent with androidId=0), or the account's saved token is no longer valid (password changed, signed out from Google security page, or account added before check-in). Fix: make sure check-in is done, then remove and re-add the account in that slot."), new wv1("NeedsBrowser", "Google wants extra verification in a browser for this account (2-step / suspicious sign-in). Fix: remove and re-add the account and finish the browser step."), new wv1("DeviceManagementRequiredOrSyncDisabled", "The account is a work/school account that needs device management. Use a personal Google account."), new wv1("ServiceDisabled", "Google disabled this service for the account (e.g. Play Games not allowed, child account or Workspace policy)."), new wv1("NotVerified", "The Google account e-mail is not verified."), new wv1("AccountDeleted", "The Google account was deleted."), new wv1("AccountDisabled", "The Google account is disabled by Google."), new wv1("CaptchaRequired", "Google requires a captcha for this account. Sign in once in a browser, then re-add the account."), new wv1("INVALID_SCOPE", "The game asked for a permission (scope) Google refused for this client."), new wv1("UNREGISTERED_ON_API_CONSOLE", "Google does not know this app + signature combination (signature spoofing / client_sig wrong)."), new wv1("InvalidSecondFactor", "2-step verification failed for the account."), new wv1("Unknown", "Google returned an unknown error."));

    /* JADX INFO: renamed from: b */
    public static final Map f11286b = ui1.m7722S(new wv1(4, "SIGN_IN_REQUIRED (no usable signed-in account for this game yet)"), new wv1(5, "INVALID_ACCOUNT (the chosen account is not valid)"), new wv1(6, "RESOLUTION_REQUIRED"), new wv1(7, "NETWORK_ERROR (no internet or Google servers unreachable)"), new wv1(8, "INTERNAL_ERROR (Google services failed internally, see the error just before)"), new wv1(10, "DEVELOPER_ERROR (app signature / client id mismatch: signature spoofing not working for this game)"), new wv1(13, "ERROR"), new wv1(14, "INTERRUPTED"), new wv1(15, "TIMEOUT"), new wv1(16, "CANCELED (sign-in screen closed or failed; see the error just before)"), new wv1(17, "API_NOT_CONNECTED (Google services not available in this slot)"), new wv1(12500, "SIGN_IN_FAILED (Google services could not finish sign-in)"), new wv1(12501, "SIGN_IN_CANCELLED (user closed the account picker)"), new wv1(12502, "SIGN_IN_CURRENTLY_IN_PROGRESS"));

    /* JADX INFO: renamed from: c */
    public static final b62 f11287c = new b62("NotOkayException:\\s*Error=([A-Za-z_]+)");

    /* JADX INFO: renamed from: d */
    public static final b62 f11288d = new b62("Setting result error status code to:\\s*(\\d+)");

    /* JADX INFO: renamed from: e */
    public static final b62 f11289e = new b62("googleSignInStatus=Status\\[code=(\\d+)");

    /* JADX INFO: renamed from: f */
    public static final b62 f11290f = new b62("GmsHttpFormClient.*[?&]?\\bandroidId=0\\b");

    /* JADX INFO: renamed from: g */
    public static final b62 f11291g = new b62("ApiException:\\s*(\\d+)");

    /* JADX INFO: renamed from: h */
    public static final b62 f11292h = new b62("\\scr_\\w+\\s*:|SafeBrowsing");

    /* JADX INFO: renamed from: i */
    public static final b62 f11293i = new b62("Cursor for query content://[\\w.]*microg\\.settings/");

    /* JADX INFO: renamed from: j */
    public static final b62 f11294j = new b62("Unexpected response code 404 for https://www\\.googleapis\\.com/games/v1\\w*/players/me");

    /* JADX INFO: renamed from: k */
    public static final List f11295k = AbstractC0654ns.m5682E(new oz0("network", new b62("(AuthSignIn|GmsHttpFormClient|AuthManager|HttpFormClient).*(UnknownHostException|SocketTimeoutException|SSLHandshakeException|ConnectException|NoRouteToHost)"), "Google sign-in could not reach Google servers (no internet, VPN/DNS blocking, or bad clock)."), new oz0("no_account", new b62("(?i)AuthSignInActivity.*(no accounts?|account(s)? (is )?empty)"), "No Google account in this slot. Add one in Manage Google services."), new oz0("gms_missing", new b62("(?i)(Google Play services is missing|SERVICE_MISSING|SERVICE_INVALID)"), "The game could not find Google services in the slot."), new oz0("gms_update", new b62("(?i)SERVICE_VERSION_UPDATE_REQUIRED"), "The game needs a newer Google services version than the one in the slot. Update Google services."), new oz0("checkin_fail", new b62("(?i)^(?!.*(GmsServicesProvider|\\bname=\\S*checkin)).*Checkin.*(fail|exception|error)"), "The device check-in of Google services failed, so Google sign-in requests are rejected."), new oz0("guest_fallback", new b62("EndFinalPartsOfLoginFlowTempAccount"), "The game gave up on Google login and continued with a guest (temporary) account."), new oz0("eos_google_err", new b62("\\sE Unity\\s*:\\s*EOSManager:OnGoogleAuthenticated"), "The game reported that Google authentication failed (see the Google error before this)."));

    /* JADX INFO: renamed from: l */
    public static final b62 f11296l = new b62("UnknownHostException|SocketTimeoutException|SSLHandshakeException|ConnectException|NoRouteToHost|CertPathValidatorException");

    /* JADX INFO: renamed from: m */
    public static final b62 f11297m = new b62("\\s(AuthSignInActivity|AuthSignInService|GmsCheckinSvc|GmsAuthManager|AuthManager|GmsHttpFormClient|HttpFormClient)\\s*:");

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static nz0 m6874a(String str) {
        str.getClass();
        if2 if2VarM974b = b62.m974b(f11287c, str);
        if (if2VarM974b == null) {
            if (f11294j.m975a(str)) {
                return nz0.NO_GAMES_PROFILE;
            }
            if (f11297m.m975a(str) && f11296l.m975a(str)) {
                return nz0.NO_INTERNET;
            }
            return null;
        }
        String str2 = (String) ((yi1) if2VarM974b.m4040M()).get(1);
        switch (str2.hashCode()) {
            case -605507559:
                if (!str2.equals("CaptchaRequired")) {
                    return null;
                }
                return nz0.NEEDS_VERIFICATION;
            case -262979598:
                if (str2.equals("DeviceManagementRequiredOrSyncDisabled")) {
                    return nz0.WORK_ACCOUNT;
                }
                return null;
            case 54813609:
                if (!str2.equals("AccountDisabled")) {
                    return null;
                }
                break;
            case 92492443:
                if (!str2.equals("NotVerified")) {
                    return null;
                }
                break;
            case 1001684413:
                if (str2.equals("BadAuthentication")) {
                    return nz0.ACCOUNT_EXPIRED;
                }
                return null;
            case 1125963354:
                if (!str2.equals("InvalidSecondFactor")) {
                    return null;
                }
                return nz0.NEEDS_VERIFICATION;
            case 1266396492:
                if (!str2.equals("AccountDeleted")) {
                    return null;
                }
                break;
            case 2020528619:
                if (!str2.equals("NeedsBrowser")) {
                    return null;
                }
                return nz0.NEEDS_VERIFICATION;
            default:
                return null;
        }
        return nz0.ACCOUNT_UNUSABLE;
    }

    /* JADX INFO: renamed from: b */
    public static String m6875b(String str) {
        if2 if2VarM974b;
        int i;
        if (al2.m253H(str, "GmsCheckinSvc", false) && al2.m253H(str, "Error=BadAuthentication", false)) {
            return "Device check-in failed because Google rejected the Google account saved in this slot (its saved sign-in token is expired or revoked). Check-in and in-game login can't work with it. Fix: remove the Google account in Manage Google services and add it again.";
        }
        if2 if2VarM974b2 = b62.m974b(f11287c, str);
        if (if2VarM974b2 != null) {
            Object obj = ((yi1) if2VarM974b2.m4040M()).get(1);
            String str2 = (String) ((yi1) if2VarM974b2.m4040M()).get(1);
            String strM3742g = (String) f11285a.get(str2);
            if (strM3742g == null) {
                strM3742g = hl0.m3742g("Google auth server returned Error=", str2, ".");
            }
            return "Google login error: Error=" + obj + ": " + strM3742g;
        }
        if (f11290f.m975a(str)) {
            return "Google token request sent with androidId=0: the slot's device check-in is NOT done, Google will reject it (BadAuthentication).";
        }
        if2 if2VarM974b3 = b62.m974b(f11288d, str);
        if (if2VarM974b3 != null) {
            int i2 = Integer.parseInt((String) ((yi1) if2VarM974b3.m4040M()).get(1));
            return "Google sign-in returned to the game with status " + i2 + " = " + m6876c(i2);
        }
        if2 if2VarM974b4 = b62.m974b(f11289e, str);
        if (if2VarM974b4 != null && (i = Integer.parseInt((String) ((yi1) if2VarM974b4.m4040M()).get(1))) != 0) {
            return "Google sign-in screen finished with status " + i + " = " + m6876c(i);
        }
        if (f11293i.m975a(str)) {
            return "The Google sign-in screen could not read Google services' settings (the Google services main process was frozen or killed by the phone's battery manager). Update the app to the latest version; if it still happens, turn off battery optimisation for Aadil Virtual and allow it to run in the background.";
        }
        if (f11294j.m975a(str)) {
            return "Google sign-in worked, but this Google account has no Play Games profile yet (Google answered \"player not found\"), so the game could not finish its login and continued as guest. Fix: open the Google Play Games app on the phone with this account once and create the profile (gamer name), then launch the game again.";
        }
        if (!al2.m253H(str, "ApiException", false) || f11292h.m975a(str) || (if2VarM974b = b62.m974b(f11291g, str)) == null) {
            for (oz0 oz0Var : f11295k) {
                if (oz0Var.f10030a.m975a(str)) {
                    return oz0Var.f10031b;
                }
            }
            return null;
        }
        int i3 = Integer.parseInt((String) ((yi1) if2VarM974b.m4040M()).get(1));
        return "Google API call failed with status " + i3 + " = " + m6876c(i3);
    }

    /* JADX INFO: renamed from: c */
    public static String m6876c(int i) {
        String str = (String) f11286b.get(Integer.valueOf(i));
        return str == null ? hl0.m3740e(i, "status code ") : str;
    }

    /* JADX INFO: renamed from: d */
    public static String m6877d(String str) {
        String str2;
        String strM6875b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        fd1 fd1Var = new fd1(str);
        while (fd1Var.hasNext()) {
            String str3 = (String) fd1Var.next();
            if (!il2.m4153G(str3, "  >> ", false) && (strM6875b = m6875b(str3)) != null) {
                String string = al2.m275d0(al2.m273b0(18, str3)).toString();
                Object pz0Var = linkedHashMap.get(strM6875b);
                if (pz0Var == null) {
                    pz0Var = new pz0(strM6875b, string);
                    linkedHashMap.put(strM6875b, pz0Var);
                }
                pz0 pz0Var2 = (pz0) pz0Var;
                pz0Var2.f10597b++;
                string.getClass();
                pz0Var2.f10598c = string;
            }
        }
        if (linkedHashMap.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("Google login analysis (from this log):\n");
        Set setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        String strM5431Q = AbstractC0617ms.m5431Q(setKeySet, "\n", null, null, null, 62);
        if (al2.m253H(strM5431Q, "Device check-in failed because Google rejected the Google account saved in this slot (its saved sign-in token is expired or revoked). Check-in and in-game login can't work with it. Fix: remove the Google account in Manage Google services and add it again.", false)) {
            str2 = "MAIN CAUSE: the Google account saved in the slot is no longer accepted by Google (check-in fails with it). Remove the account and add it again.";
        } else if (al2.m253H(strM5431Q, "Google sign-in worked, but this Google account has no Play Games profile yet (Google answered \"player not found\"), so the game could not finish its login and continued as guest. Fix: open the Google Play Games app on the phone with this account once and create the profile (gamer name), then launch the game again.", false)) {
            str2 = "MAIN CAUSE: the Google account has no Play Games profile. Create it in the Google Play Games app, then launch again.";
        } else if (al2.m253H(strM5431Q, "The Google sign-in screen could not read Google services' settings (the Google services main process was frozen or killed by the phone's battery manager). Update the app to the latest version; if it still happens, turn off battery optimisation for Aadil Virtual and allow it to run in the background.", false)) {
            str2 = "MAIN CAUSE: the Google sign-in screen crashed because the Google services main process could not be reached (frozen or killed by the phone).";
        } else if (al2.m253H(strM5431Q, "androidId=0", false)) {
            str2 = "MAIN CAUSE: device check-in not done in the slot -> Google rejects login. Open Manage Google services (check-in runs), then remove and re-add the account if it still fails.";
        } else if (al2.m253H(strM5431Q, "BadAuthentication", false)) {
            str2 = "MAIN CAUSE: Google rejected the account's saved sign-in. Remove and re-add the Google account in this slot.";
        } else if (al2.m253H(strM5431Q, "NeedsBrowser", false)) {
            str2 = "MAIN CAUSE: the account needs browser verification. Remove and re-add the account.";
        } else if (al2.m253H(strM5431Q, "DEVELOPER_ERROR", false) || al2.m253H(strM5431Q, "UNREGISTERED_ON_API_CONSOLE", false)) {
            str2 = "MAIN CAUSE: game signature not accepted (signature spoofing for this game is not working).";
        } else if (al2.m253H(strM5431Q, "NETWORK_ERROR", false) || al2.m253H(strM5431Q, "reach Google servers", false)) {
            str2 = "MAIN CAUSE: network problem reaching Google.";
        } else {
            str2 = al2.m253H(strM5431Q, "SIGN_IN_CANCELLED", false) ? "MAIN CAUSE: the sign-in screen was closed by the user." : null;
        }
        if (str2 != null) {
            sb.append("  ");
            sb.append(str2);
            sb.append('\n');
        }
        for (Object obj : linkedHashMap.values()) {
            obj.getClass();
            pz0 pz0Var3 = (pz0) obj;
            sb.append("  - ");
            sb.append(pz0Var3.f10596a);
            sb.append(" [x");
            sb.append(pz0Var3.f10597b);
            sb.append(", last ");
            sb.append(pz0Var3.f10598c);
            sb.append("]\n");
        }
        return sb.toString();
    }
}
