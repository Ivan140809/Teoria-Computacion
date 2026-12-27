package tc;
import java.io.InputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.reactivex.rxjava3.core.Observable;
import tc.json.University;

public class Datos {

    public static Observable<University> getObservable() {
        University[] data;
        try (InputStream inputStream = Datos.class.getClassLoader().getResourceAsStream("json/universities.json")) {
            if (inputStream == null) {
                throw new IllegalArgumentException("File not found in classpath: json/universities.json");
            }
            data = new ObjectMapper().readValue(inputStream, University[].class);
            return Observable.fromArray(data);
        } catch (Exception e) {
            e.printStackTrace();
            return Observable.empty();
        }
    }

}
