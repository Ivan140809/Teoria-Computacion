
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
    "school_id",
    "school_name",
    "professors"
})
@Generated("jsonschema2pojo")
public class School {

    @JsonProperty("school_id")
    private String schoolId;
    @JsonProperty("school_name")
    private String schoolName;
    @JsonProperty("professors")
    private List<Professor> professors = new ArrayList<Professor>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<String, Object>();

    @JsonProperty("school_id")
    public String getSchoolId() {
        return schoolId;
    }

    @JsonProperty("school_id")
    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    @JsonProperty("school_name")
    public String getSchoolName() {
        return schoolName;
    }

    @JsonProperty("school_name")
    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    @JsonProperty("professors")
    public List<Professor> getProfessors() {
        return professors;
    }

    @JsonProperty("professors")
    public void setProfessors(List<Professor> professors) {
        this.professors = professors;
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
        sb.append(School.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("schoolId");
        sb.append('=');
        sb.append(((this.schoolId == null)?"<null>":this.schoolId));
        sb.append(',');
        sb.append("schoolName");
        sb.append('=');
        sb.append(((this.schoolName == null)?"<null>":this.schoolName));
        sb.append(',');
        sb.append("professors");
        sb.append('=');
        sb.append(((this.professors == null)?"<null>":this.professors));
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
        result = ((result* 31)+((this.professors == null)? 0 :this.professors.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.schoolName == null)? 0 :this.schoolName.hashCode()));
        result = ((result* 31)+((this.schoolId == null)? 0 :this.schoolId.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof School) == false) {
            return false;
        }
        School rhs = ((School) other);
        return (((((this.professors == rhs.professors)||((this.professors!= null)&&this.professors.equals(rhs.professors)))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.schoolName == rhs.schoolName)||((this.schoolName!= null)&&this.schoolName.equals(rhs.schoolName))))&&((this.schoolId == rhs.schoolId)||((this.schoolId!= null)&&this.schoolId.equals(rhs.schoolId))));
    }

}
