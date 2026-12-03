package p000;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: renamed from: qe */
/* JADX INFO: loaded from: classes.dex */
public final class C0760qe {

    /* JADX INFO: renamed from: a */
    public final long f10879a;

    public C0760qe(long j) {
        this.f10879a = j;
    }

    /* JADX INFO: renamed from: a */
    public static C0760qe m6741a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        C0760qe c0760qe = new C0760qe(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return c0760qe;
                    }
                    C0760qe c0760qe2 = new C0760qe(jsonReader.nextLong());
                    jsonReader.close();
                    return c0760qe2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C0760qe) && this.f10879a == ((C0760qe) obj).f10879a;
    }

    public final int hashCode() {
        long j = this.f10879a;
        return ((int) ((j >>> 32) ^ j)) ^ 1000003;
    }

    public final String toString() {
        return hl0.m3744i(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.f10879a, "}");
    }
}
