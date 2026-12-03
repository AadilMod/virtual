package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c61 implements cc3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1578a;

    /* JADX INFO: renamed from: b */
    public ArrayList f1579b;

    public c61(int i) {
        this.f1578a = i;
        switch (i) {
            case 1:
                break;
            default:
                this.f1579b = new ArrayList();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1311a(Object obj, String str) {
        this.f1579b.add(str + "=" + obj);
    }

    /* JADX INFO: renamed from: b */
    public void m1312b(String str) throws ib3 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f1579b = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("authorizedDomains");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.f1579b.add(jSONArrayOptJSONArray.getString(i));
                }
            }
        } catch (JSONException e) {
            throw v41.m7875A(e, "c61", str);
        }
    }

    public String toString() {
        switch (this.f1578a) {
            case 0:
                return this.f1579b.toString();
            default:
                return super.toString();
        }
    }

    @Override // p000.cc3
    public /* bridge */ /* synthetic */ cc3 zza(String str) throws ib3 {
        m1312b(str);
        return this;
    }
}
