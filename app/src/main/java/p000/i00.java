package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.internal.p004authapi.C0153b;
import com.google.android.gms.tasks.Task;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i00 extends j00 {

    /* JADX INFO: renamed from: d */
    public final Context f5303d;

    /* JADX INFO: renamed from: e */
    public b00 f5304e;

    /* JADX INFO: renamed from: f */
    public Executor f5305f;

    /* JADX INFO: renamed from: g */
    public CancellationSignal f5306g;

    /* JADX INFO: renamed from: h */
    public final h00 f5307h;

    public i00(Context context) {
        context.getClass();
        this.f5303d = context;
        this.f5307h = new h00(this, new Handler(Looper.getMainLooper()), 0);
    }

    /* JADX INFO: renamed from: c */
    public final xw0 m3914c(ug2 ug2Var) throws qw0, bx0, uw0 {
        Object obj;
        String string;
        AbstractC0746q1 j90Var;
        p12 p12Var = ug2Var.f12795o;
        String str = ug2Var.f12793m;
        String str2 = ug2Var.f12787a;
        String str3 = ug2Var.f12792f;
        boolean z = true;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            j90Var = new j90(str3, bundle, 1);
        } else {
            lz0 lz0Var = null;
            JSONObject jSONObject = null;
            if (str != null) {
                str2.getClass();
                String str4 = ug2Var.f12788b;
                String str5 = str4 != null ? str4 : null;
                String str6 = ug2Var.f12789c;
                String str7 = str6 != null ? str6 : null;
                String str8 = ug2Var.f12790d;
                String str9 = str8 != null ? str8 : null;
                String str10 = ug2Var.f12794n;
                String str11 = str10 != null ? str10 : null;
                Uri uri = ug2Var.f12791e;
                lz0Var = new lz0(str2, str, str5, str9, str7, uri != null ? uri : null, str11);
            } else if (p12Var != null) {
                C0720pc c0720pc = p12Var.f10070f;
                C0638nc c0638nc = p12Var.f10069e;
                C0675oc c0675oc = p12Var.f10068d;
                LinkedHashMap linkedHashMap = q12.f10631a;
                JSONObject jSONObject2 = new JSONObject();
                if (c0675oc != null) {
                    obj = c0675oc;
                } else if (c0638nc != null) {
                    obj = c0638nc;
                } else {
                    if (c0720pc == null) {
                        C0933v1.m7860g("No response set.");
                        return null;
                    }
                    obj = c0720pc;
                }
                if (obj instanceof C0720pc) {
                    C0720pc c0720pc2 = (C0720pc) obj;
                    og0 og0Var = c0720pc2.f10264a;
                    og0Var.getClass();
                    String str12 = c0720pc2.f10265b;
                    C0405h c0405h = (C0405h) q12.f10631a.get(og0Var);
                    if (c0405h == null) {
                        throw new bx0(new C0405h(26), li2.m5067h("unknown fido gms exception - ", str12));
                    }
                    if (og0Var == og0.NOT_ALLOWED_ERR && str12 != null && al2.m253H(str12, "Unable to get sync account", false)) {
                        throw new qw0("Passkey retrieval was cancelled by the user.");
                    }
                    throw new bx0(c0405h, str12);
                }
                if (obj instanceof C0638nc) {
                    try {
                        pj3 pj3Var = p12Var.f10067c;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (pj3Var != null && pj3Var.m6500x().length > 0) {
                                jSONObject3.put("rawId", do0.m2314q(pj3Var.m6500x()));
                            }
                            String str13 = p12Var.f10072n;
                            if (str13 != null) {
                                jSONObject3.put("authenticatorAttachment", str13);
                            }
                            String str14 = p12Var.f10066b;
                            if (str14 != null && c0720pc == null) {
                                jSONObject3.put("type", str14);
                            }
                            String str15 = p12Var.f10065a;
                            if (str15 != null) {
                                jSONObject3.put("id", str15);
                            }
                            String str16 = "response";
                            if (c0638nc != null) {
                                jSONObject = c0638nc.m5603e();
                            } else if (c0675oc != null) {
                                jSONObject = c0675oc.m5844e();
                            } else {
                                if (c0720pc != null) {
                                    try {
                                        jSONObject = new JSONObject();
                                        jSONObject.put("code", c0720pc.f10264a.f9028a);
                                        String str17 = c0720pc.f10265b;
                                        if (str17 != null) {
                                            jSONObject.put("message", str17);
                                        }
                                        str16 = "error";
                                    } catch (JSONException e) {
                                        throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e);
                                    }
                                }
                                z = false;
                            }
                            if (jSONObject != null) {
                                jSONObject3.put(str16, jSONObject);
                            }
                            C0564lc c0564lc = p12Var.f10071m;
                            if (c0564lc != null) {
                                jSONObject3.put("clientExtensionResults", c0564lc.m5012c());
                            } else if (z) {
                                jSONObject3.put("clientExtensionResults", new JSONObject());
                            }
                            string = jSONObject3.toString();
                            string.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new uw0("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(obj.getClass().getName()));
                    string = jSONObject2.toString();
                    string.getClass();
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", string);
                j90Var = new j90(string, bundle2, 2);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
            }
            j90Var = lz0Var;
        }
        if (j90Var != null) {
            return new xw0(j90Var);
        }
        throw new uw0("When attempting to convert get response, null credential found", 2);
    }

    /* JADX INFO: renamed from: d */
    public final b00 m3915d() {
        b00 b00Var = this.f5304e;
        if (b00Var != null) {
            return b00Var;
        }
        mb1.m5284A("callback");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final Executor m3916e() {
        Executor executor = this.f5305f;
        if (executor != null) {
            return executor;
        }
        mb1.m5284A("executor");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final void m3917f(vw0 vw0Var, CancellationSignal cancellationSignal, Executor executor, b00 b00Var) {
        vw0Var.getClass();
        b00Var.getClass();
        executor.getClass();
        this.f5306g = cancellationSignal;
        this.f5304e = b00Var;
        this.f5305f = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (x00.m8421a(cancellationSignal)) {
            return;
        }
        Context context = this.f5303d;
        context.getClass();
        int i = 0;
        C0912uh c0912uh = new C0912uh(false);
        C0800rh c0800rh = new C0800rh(false, null, null, true, null, null, false);
        C0875th c0875th = new C0875th(false, null, null);
        C0837sh c0837sh = new C0837sh(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        int i2 = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        for (gx0 gx0Var : vw0Var.f13629a) {
        }
        i73 i73VarM6238d = AbstractC0694on.m6238d(context);
        new C0800rh(false, null, null, true, null, null, false);
        C0949vh c0949vh = new C0949vh(c0912uh, c0800rh, i73VarM6238d.f5413l, false, 0, c0875th, c0837sh, false);
        C0497jj c0497jjM6286a = op2.m6286a();
        c0497jjM6286a.f6221e = new rj0[]{new rj0("auth_api_credentials_begin_sign_in", 8L)};
        c0497jjM6286a.f6220d = new C0153b(i73VarM6238d, c0949vh, i);
        c0497jjM6286a.f6219c = false;
        c0497jjM6286a.f6218b = 1553;
        Task taskM7851b = i73VarM6238d.m7851b(0, c0497jjM6286a.m4487a());
        int i3 = 4;
        taskM7851b.addOnSuccessListener(new C1084z4(new f11(i3, cancellationSignal, this), 5)).addOnFailureListener(new C0058b5(i3, this, cancellationSignal));
    }
}
