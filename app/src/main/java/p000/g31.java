package p000;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g31 implements h20 {

    /* JADX INFO: renamed from: a */
    public final ly0 f4347a;

    /* JADX INFO: renamed from: b */
    public final int f4348b;

    /* JADX INFO: renamed from: c */
    public HttpURLConnection f4349c;

    /* JADX INFO: renamed from: d */
    public InputStream f4350d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f4351e;

    public g31(ly0 ly0Var, int i) {
        this.f4347a = ly0Var;
        this.f4348b = i;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: a */
    public final Class mo249a() {
        return InputStream.class;
    }

    /* JADX INFO: renamed from: b */
    public final InputStream m3267b(URL url, int i, URL url2, Map map) throws C0323es {
        int responseCode;
        int responseCode2 = -1;
        if (i >= 5) {
            throw new C0323es("Too many (> 5) redirects!", -1, (IOException) null);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new C0323es("In re-direct loop", -1, (IOException) null);
                }
            } catch (URISyntaxException unused) {
            }
        }
        int i2 = this.f4348b;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(i2);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f4349c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.f4350d = this.f4349c.getInputStream();
                if (this.f4351e) {
                    return null;
                }
                try {
                    responseCode = this.f4349c.getResponseCode();
                } catch (IOException unused2) {
                    Log.isLoggable("HttpUrlFetcher", 3);
                    responseCode = -1;
                }
                int i3 = responseCode / 100;
                if (i3 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f4349c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.f4350d = new C0402gx(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                httpURLConnection2.getContentEncoding();
                            }
                            this.f4350d = httpURLConnection2.getInputStream();
                        }
                        return this.f4350d;
                    } catch (IOException e) {
                        try {
                            responseCode2 = httpURLConnection2.getResponseCode();
                        } catch (IOException unused3) {
                            Log.isLoggable("HttpUrlFetcher", 3);
                        }
                        throw new C0323es("Failed to obtain InputStream", responseCode2, e);
                    }
                }
                if (i3 != 3) {
                    if (responseCode == -1) {
                        throw new C0323es("Http request failed", responseCode, (IOException) null);
                    }
                    try {
                        throw new C0323es(this.f4349c.getResponseMessage(), responseCode, (IOException) null);
                    } catch (IOException e2) {
                        throw new C0323es("Failed to get a response message", responseCode, e2);
                    }
                }
                String headerField = this.f4349c.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new C0323es("Received empty or null redirect url", responseCode, (IOException) null);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    mo250d();
                    return m3267b(url3, i + 1, url, map);
                } catch (MalformedURLException e3) {
                    throw new C0323es(li2.m5067h("Bad redirect url: ", headerField), responseCode, e3);
                }
            } catch (IOException e4) {
                try {
                    responseCode2 = this.f4349c.getResponseCode();
                } catch (IOException unused4) {
                    Log.isLoggable("HttpUrlFetcher", 3);
                }
                throw new C0323es("Failed to connect or obtain data", responseCode2, e4);
            }
        } catch (IOException e5) {
            throw new C0323es("URL.openConnection threw", 0, e5);
        }
    }

    @Override // p000.h20
    public final void cancel() {
        this.f4351e = true;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        InputStream inputStream = this.f4350d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f4349c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f4349c = null;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) {
        ly0 ly0Var = this.f4347a;
        int i = sf1.f11944a;
        SystemClock.elapsedRealtimeNanos();
        try {
            g20Var.mo878f(m3267b(ly0Var.m5203d(), 0, null, ly0Var.f7553b.mo3998a()));
        } catch (IOException e) {
            Log.isLoggable("HttpUrlFetcher", 3);
            g20Var.mo877c(e);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        return 2;
    }
}
