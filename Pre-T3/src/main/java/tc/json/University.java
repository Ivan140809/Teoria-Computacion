
package tc.json;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "university_id",
    "university_name",
    "schools"
})
@Generated("jsonschema2pojo")
public class University {

    @JsonProperty("university_id")
    private String universityId;
    @JsonProperty("university_name")
    private String universityName;
    @JsonProperty("schools")
    private List<School> schools = new ArrayList<School>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    @JsonProperty("university_id")
    public String getUniversityId() {
        return universityId;
    }

    @JsonProperty("university_id")
    public void setUniversityId(String universityId) {
        this.universityId = universityId;
    }

    @JsonProperty("university_name")
    public String getUniversityName() {
        return universityName;
    }

    @JsonProperty("university_name")
    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    @JsonProperty("schools")
    public List<School> getSchools() {
        return schools;
    }

    @JsonProperty("schools")
    public void setSchools(List<School> schools) {
        this.schools = schools;
    }

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(University.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("universityId");
        sb.append('=');
        sb.append(((this.universityId == null)?"<null>":this.universityId));
        sb.append(',');
        sb.append("universityName");
        sb.append('=');
        sb.append(((this.universityName == null)?"<null>":this.universityName));
        sb.append(',');
        sb.append("schools");
        sb.append('=');
        sb.append(((this.schools == null)?"<null>":this.schools));
        sb.append(',');
        sb.append("additionalProperties");
        sb.append('=');
        sb.append(((this.additionalProperties == null)?"<null>":this.additionalProperties));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = ((result* 31)+((this.universityName == null)? 0 :this.universityName.hashCode()));
        result = ((result* 31)+((this.universityId == null)? 0 :this.universityId.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.schools == null)? 0 :this.schools.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof University) == false) {
            return false;
        }
        University rhs = ((University) other);
        return (((((this.universityName == rhs.universityName)||((this.universityName!= null)&&this.universityName.equals(rhs.universityName)))&&((this.universityId == rhs.universityId)||((this.universityId!= null)&&this.universityId.equals(rhs.universityId))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.schools == rhs.schools)||((this.schools!= null)&&this.schools.equals(rhs.schools))));
    }

}
