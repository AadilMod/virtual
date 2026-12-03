package p000;

/* JADX INFO: loaded from: classes.dex */
public enum nz0 {
    ACCOUNT_EXPIRED("Google sign-in expired", "Last time, Google login in the game failed because Google no longer accepts the sign-in saved for your Google account (it expired, or your password or security settings changed).\n\nFix: open Manage Google services, remove the Google account, then add it again.", true),
    NEEDS_VERIFICATION("Google needs you to verify", "Last time, Google login in the game failed because Google wants extra verification for your account (2-step or a security check).\n\nFix: open Manage Google services, remove the Google account, add it again and finish every verification step.", true),
    ACCOUNT_UNUSABLE("This Google account can't be used", "Last time, Google login in the game failed because Google reports this account as disabled, deleted or not verified.\n\nFix: open Manage Google services and add a different, working Google account.", true),
    WORK_ACCOUNT("Use a personal Google account", "Last time, Google login in the game failed because the account is a work or school account that requires device management.\n\nFix: open Manage Google services and add a personal Google account instead.", true),
    NO_GAMES_PROFILE("Create your Play Games profile", "Last time, Google sign-in worked but the game could not log in, because this Google account has no Play Games profile yet.\n\nFix: open the Google Play Games app on your phone with the same account (or play.google.com/games/profile in a browser), create your profile, then launch the game again.", false),
    NO_INTERNET("Couldn't reach Google", "Last time, Google login in the game failed because Google's servers could not be reached.\n\nFix: check your internet connection, turn off any VPN, ad blocker or Private DNS, and make sure your phone's date and time are set automatically. Then launch again.", false);


    /* JADX INFO: renamed from: a */
    public final String f8773a;

    /* JADX INFO: renamed from: b */
    public final String f8774b;

    /* JADX INFO: renamed from: c */
    public final boolean f8775c;

    nz0(String str, String str2, boolean z) {
        this.f8773a = str;
        this.f8774b = str2;
        this.f8775c = z;
    }
}
