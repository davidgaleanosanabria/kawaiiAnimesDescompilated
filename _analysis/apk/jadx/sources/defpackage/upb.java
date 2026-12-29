package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class upb extends l3 {
    public static final Parcelable.Creator<upb> CREATOR = new zzb(2);
    public final int D;
    public final Uri E;
    public final int F;
    public final int G;

    /* JADX WARN: Illegal instructions before constructor call */
    public upb(JSONObject jSONObject) {
        Uri uri = Uri.EMPTY;
        if (jSONObject.has("url")) {
            try {
                uri = Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
        this(uri, jSONObject.optInt("width", 0), jSONObject.optInt("height", 0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof upb)) {
            upb upbVar = (upb) obj;
            if (Objects.equals(this.E, upbVar.E) && this.F == upbVar.F && this.G == upbVar.G) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.E, Integer.valueOf(this.F), Integer.valueOf(this.G));
    }

    public final String toString() {
        Locale locale = Locale.US;
        String string = this.E.toString();
        StringBuilder sbS = dl4.s("Image ", this.F, "x", this.G, " ");
        sbS.append(string);
        return sbS.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.S(parcel, 1, this.D);
        od7.Y(parcel, 2, this.E, i);
        od7.S(parcel, 3, this.F);
        od7.S(parcel, 4, this.G);
        od7.h0(parcel, iD0);
    }

    public upb(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            fi3.j("url cannot be null");
            throw null;
        }
        if (i < 0 || i2 < 0) {
            fi3.j("width and height must not be negative");
            throw null;
        }
    }

    public upb(int i, Uri uri, int i2, int i3) {
        this.D = i;
        this.E = uri;
        this.F = i2;
        this.G = i3;
    }
}
